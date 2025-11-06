# Sistema de Gestion de Prestamos - Biblioteca APEC

## CAMBIOS IMPLEMENTADOS

### 1. Sistema de Login
- ❌ **Eliminado**: Boton de registro publico
- ✅ **Solo el bibliotecario puede registrar usuarios**

### 2. Sistema de Prestamos Completo

#### Para Estudiantes y Maestros:
- Pueden **solicitar prestamos** de libros
- Las solicitudes quedan en estado **"Pendiente"**
- Pueden ver el **estado de sus solicitudes**:
  - Pendiente de Aprobacion
  - Aprobado (libro prestado)
  - Devuelto
  - Rechazado
- Ven **alertas de vencimiento** de libros prestados
- Pueden ver **multas** por retraso

#### Para Bibliotecarios:
- Ven **todas las solicitudes pendientes**
- Pueden **aprobar o rechazar** solicitudes
- Pueden **recibir devoluciones** de libros
- Sistema con **4 pestanas**:
  1. Solicitudes Pendientes
  2. Prestamos Activos (libros prestados)
  3. Historial de Devoluciones
  4. Todos los Prestamos
- Calculo automatico de **multas por retraso**
- Pueden crear prestamos directos sin solicitud

### 3. Sistema de Reportes (PDF)
El bibliotecario puede generar 5 tipos de reportes:

1. **Reporte de Todos los Prestamos**
   - Listado completo del historico

2. **Solicitudes Pendientes**
   - Prestamos esperando aprobacion

3. **Prestamos Activos**
   - Libros que deben ser devueltos
   - Muestra quien tiene cada libro

4. **Historial de Devoluciones**
   - Libros ya devueltos
   - Dias de retraso

5. **Reporte de Multas**
   - Multas generadas por retrasos
   - Total recaudado

Los reportes se pueden:
- Ver en pantalla
- Imprimir
- Guardar como PDF

---

## INSTRUCCIONES DE INSTALACION

### Paso 1: Actualizar Base de Datos

**IMPORTANTE**: Si ya tienes datos en tu base de datos, ejecuta este script de migracion:

```bash
psql -U postgres -d 2biblioteca_apec -f database/migration_prestamos.sql
```

Este script:
- Agrega las nuevas columnas necesarias
- Mantiene todos tus datos existentes
- Actualiza los prestamos antiguos

**Si es una instalacion nueva**, ejecuta:

```bash
psql -U postgres -d 2biblioteca_apec -f database/schema.sql
```

### Paso 2: Compilar Proyecto

```bash
mvn clean package
```

### Paso 3: Desplegar en Tomcat

1. Copia el archivo WAR generado a Tomcat:
   ```
   target/P2-biblioteca-apec.war → [TOMCAT_HOME]/webapps/
   ```

2. O configura en IntelliJ (ver INSTRUCCIONES_COMPILACION.md)

---

## COMO USAR EL SISTEMA

### Para Estudiantes/Maestros:

1. **Login** con tu cedula y contrasena
2. En el **Dashboard**, haz clic en "Ver Mis Prestamos"
3. Haz clic en **"Solicitar Prestamo"**
4. Selecciona el libro que deseas
5. Agrega un comentario (opcional)
6. Haz clic en **"Enviar Solicitud"**
7. Espera a que el bibliotecario apruebe tu solicitud
8. Cuando sea aprobado, podras retirar el libro
9. Tienes **14 dias** para devolverlo
10. Si te retrasas, pagaras **RD$ 50.00 por dia**

### Para Bibliotecarios:

#### Gestionar Solicitudes:
1. Ve a **"Gestion de Prestamos"**
2. En la pestana **"Solicitudes Pendientes"** veras todas las solicitudes
3. Puedes:
   - **Aprobar**: El usuario podra retirar el libro
   - **Rechazar**: La solicitud sera rechazada

#### Recibir Devoluciones:
1. Ve a la pestana **"Prestamos Activos"**
2. Cuando un estudiante devuelve un libro, haz clic en **"Recibir Devolucion"**
3. El sistema calculara automaticamente:
   - Si hay retraso
   - Cuantos dias de retraso
   - El monto de la multa

#### Crear Prestamo Directo:
1. Haz clic en **"Crear Prestamo Directo"**
2. Selecciona el usuario y el libro
3. El prestamo se crea automaticamente como **Aprobado**

#### Generar Reportes:
1. Ve a **"Reportes"** desde el Dashboard
2. Selecciona el tipo de reporte que necesitas
3. El reporte se abrira en una nueva ventana
4. Haz clic en **"Imprimir/Guardar PDF"**
5. Selecciona **"Guardar como PDF"** en el dialogo de impresion

---

## ESTADOS DE PRESTAMO

| Estado | Descripcion | Color |
|--------|-------------|-------|
| **Pendiente** | Solicitud esperando aprobacion | Amarillo |
| **Aprobado** | Libro prestado al usuario | Azul |
| **Devuelto** | Libro ya fue devuelto | Verde |
| **Rechazado** | Solicitud fue rechazada | Rojo |

---

## REGLAS DEL SISTEMA

1. **Periodo de Prestamo**: 14 dias
2. **Multa por Retraso**: RD$ 50.00 por dia
3. **Solo el bibliotecario puede**:
   - Aprobar solicitudes
   - Recibir devoluciones
   - Registrar nuevos usuarios
   - Generar reportes

4. **Estudiantes y Maestros pueden**:
   - Solicitar prestamos
   - Ver sus prestamos
   - Ver catalogo de libros

---

## USUARIOS DE PRUEBA

### Bibliotecario:
- **Cedula**: 001-0123456-7
- **Contrasena**: admin123

### Estudiante:
- **Cedula**: 001-0234567-8
- **Contrasena**: estudiante123

### Maestro:
- **Cedula**: 001-0345678-9
- **Contrasena**: maestro123

---

## ARCHIVOS MODIFICADOS

### Base de Datos:
- `database/schema.sql` - Schema completo actualizado
- `database/migration_prestamos.sql` - Script de migracion

### Backend:
- `PrestamoDAO.java` - Metodos para aprobar, rechazar, devolver
- `PrestamoServlet.java` - Logica por roles
- `ReporteServlet.java` - **NUEVO**: Generacion de reportes
- `Prestamo.java` - Modelo actualizado

### Frontend:
- `login.jsp` - Sin boton de registro
- `prestamos.jsp` - Vista del bibliotecario con pestanas
- `mis_prestamos.jsp` - **NUEVO**: Vista de estudiantes/maestros
- `reportes.jsp` - **NUEVO**: Menu de reportes
- `dashboard_bibliotecario.jsp` - Con boton de reportes
- `dashboard_estudiante.jsp` - Con acceso a prestamos
- `dashboard_maestro.jsp` - Con acceso a prestamos

---

## SOLUCION DE PROBLEMAS

### Error: "Column estado_prestamo does not exist"
**Solucion**: Ejecuta el script de migracion:
```bash
psql -U postgres -d 2biblioteca_apec -f database/migration_prestamos.sql
```

### No veo mis prestamos
**Solucion**:
1. Verifica que hayas iniciado sesion
2. El servlet redirige automaticamente segun tu rol
3. Bibliotecarios ven todos los prestamos
4. Estudiantes/Maestros solo ven los suyos

### Los reportes no se generan
**Solucion**:
1. Verifica que seas bibliotecario
2. Los reportes se abren en nueva ventana
3. Desactiva el bloqueador de ventanas emergentes

---

## FLUJO COMPLETO DEL SISTEMA

```
Estudiante/Maestro                Bibliotecario
       |                                 |
       |---> Solicita Prestamo           |
       |     (Estado: Pendiente)         |
       |                                 |
       |                          <------|  Ve Solicitud
       |                          <------|  Aprueba
       |                                 |
       |<--- Notificacion                |
       |     (Estado: Aprobado)          |
       |                                 |
       |---> Retira el Libro             |
       |     (14 dias para devolver)     |
       |                                 |
       |---> Devuelve el Libro           |
       |                                 |
       |                          <------|  Recibe Devolucion
       |                          <------|  Sistema calcula multa
       |                                 |
       |<--- Estado: Devuelto            |
       |     Multa: RD$ XX.XX            |
```

---

## SOPORTE

Para mas ayuda, consulta:
- `README.md` - Configuracion general
- `INSTRUCCIONES_COMPILACION.md` - Compilacion y despliegue
- Este archivo - Sistema de prestamos

---

**Desarrollado para Biblioteca APEC**
**Fecha**: Enero 2025
