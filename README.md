# Sistema de Gestion de Biblioteca Universitaria APEC

## P2-biblioteca-apec

Sistema web de gestion de biblioteca desarrollado con Jakarta EE, JSP, Servlets y PostgreSQL.

---

## Requisitos del Sistema

- **Java JDK 11** o superior
- **Apache Tomcat 10.1.46**
- **PostgreSQL 12** o superior
- **Maven 3.6** o superior
- **IntelliJ IDEA** (recomendado)

---

## Configuracion de la Base de Datos

### 1. Crear la base de datos en PostgreSQL

Abrir pgAdmin o psql y ejecutar:

```sql
CREATE DATABASE 2biblioteca_apec;
```

### 2. Ejecutar el script de schema

Conectarse a la base de datos y ejecutar el archivo `database/schema.sql`:

```bash
psql -U postgres -d 2biblioteca_apec -f database/schema.sql
```

O desde pgAdmin:
- Abrir Query Tool
- Cargar el archivo `database/schema.sql`
- Ejecutar

### 3. Verificar la conexion

Los parametros de conexion estan configurados en:
- **Host:** localhost
- **Puerto:** 5432
- **Base de datos:** 2biblioteca_apec
- **Usuario:** postgres
- **Contrasena:** 123456

Si necesitas cambiar estos valores, edita el archivo:
`src/main/java/apec/biblioteca/dao/DBConnection.java`

---

## Configuracion del Proyecto en IntelliJ IDEA

### 1. Importar el proyecto

1. Abrir IntelliJ IDEA
2. File > Open
3. Seleccionar la carpeta del proyecto `P2-biblioteca-apec`
4. Esperar a que Maven descargue las dependencias

### 2. Configurar Tomcat

1. Run > Edit Configurations
2. Clic en el signo "+" y seleccionar "Tomcat Server > Local"
3. En la pestana "Server":
   - Application server: Buscar la instalacion de Tomcat 10.1.46
   - HTTP port: 8080
4. En la pestana "Deployment":
   - Clic en "+" y seleccionar "Artifact"
   - Seleccionar `P2-biblioteca-apec:war exploded`
   - Application context: `/` o `/P2-biblioteca-apec`
5. Aplicar y OK

### 3. Compilar el proyecto

```bash
mvn clean install
```

O desde IntelliJ:
- Abrir la ventana Maven (View > Tool Windows > Maven)
- Lifecycle > clean
- Lifecycle > install

### 4. Ejecutar la aplicacion

**IMPORTANTE**: Si obtienes errores 404, consulta el archivo `INSTRUCCIONES_COMPILACION.md` para pasos detallados.

1. Clic en el boton "Run" (triangulo verde)
2. Tomcat iniciara automaticamente
3. El navegador se abrira en: `http://localhost:8080/P2_biblioteca_apec_war/`

**NOTA**: La URL depende del Application Context configurado en Tomcat.

---

## Usuarios de Prueba

El sistema incluye 3 usuarios de prueba:

### Bibliotecario (Acceso completo)
- **Cedula:** 001-0123456-7
- **Contrasena:** admin123

### Estudiante
- **Cedula:** 001-0234567-8
- **Contrasena:** estudiante123

### Maestro
- **Cedula:** 001-0345678-9
- **Contrasena:** maestro123

---

## Estructura del Proyecto

```
P2-biblioteca-apec/
│
├── src/main/java/apec/biblioteca/
│   ├── controller/          # Servlets (LoginServlet, RegistroServlet, etc.)
│   ├── dao/                 # Acceso a datos (UsuarioDAO, LibroDAO, etc.)
│   ├── model/               # Modelos POJO (Usuario, Libro, Prestamo, etc.)
│   └── util/                # Utilidades (CedulaValidator)
│
├── src/main/webapp/
│   ├── WEB-INF/
│   │   ├── views/           # Archivos JSP (login.jsp, registro.jsp, etc.)
│   │   └── web.xml          # Descriptor de despliegue
│   ├── assets/
│   │   └── css/             # Archivos CSS
│   └── index.jsp            # Pagina de inicio
│
├── database/
│   └── schema.sql           # Script de creacion de BD
│
├── pom.xml                  # Configuracion Maven
└── README.md                # Este archivo
```

---

## Funcionalidades Implementadas

### Modulos Principales

1. **Autenticacion**
   - Login con cedula y contrasena
   - Registro de nuevos usuarios
   - Validacion de cedula dominicana
   - Dashboards segun rol (Estudiante, Maestro, Bibliotecario)

2. **Gestion de Libros**
   - CRUD completo (solo Bibliotecario)
   - Consulta de catalogo (todos los roles)
   - Busqueda por ciencia e idioma

3. **Gestion de Usuarios**
   - CRUD de usuarios (solo Bibliotecario)
   - Asignacion de roles

4. **Prestamos y Devoluciones**
   - Registro de prestamos
   - Control de fechas
   - Historial por usuario

5. **Entidades Catalogadas**
   - Tipos de Bibliografia
   - Editoras
   - Idiomas
   - Autores
   - Ciencias

---

## Validacion de Cedula Dominicana

El sistema implementa el algoritmo de validacion de cedulas dominicanas:

```java
public static boolean validarCedula(String cedula) {
    int total = 0;
    String limpia = cedula.replace("-", "").trim();
    if (limpia.length() != 11) return false;
    int[] multiplicadores = {1,2,1,2,1,2,1,2,1,2,1};
    for (int i = 0; i < limpia.length(); i++) {
        int digito = Character.getNumericValue(limpia.charAt(i)) * multiplicadores[i];
        if (digito < 10) total += digito;
        else total += (digito / 10) + (digito % 10);
    }
    return total % 10 == 0;
}
```

---

## Tecnologias Utilizadas

- **Backend:** Jakarta EE 10 (Servlets 6.0, JSP 3.1)
- **Base de Datos:** PostgreSQL 12+
- **Frontend:** JSP, JSTL, Bootstrap 5
- **Servidor:** Apache Tomcat 10.1.46
- **Build Tool:** Maven 3.6+
- **Seguridad:** BCrypt para hash de contrasenas

---

## Notas Importantes

1. **Puerto de PostgreSQL:** Asegurate de que PostgreSQL este corriendo en el puerto 5432
2. **Driver JDBC:** El driver de PostgreSQL se descarga automaticamente via Maven
3. **Encoding:** Todos los archivos usan UTF-8
4. **Contrasenas:** Las contrasenas se almacenan hasheadas con BCrypt
5. **Sesiones:** Las sesiones expiran despues de 30 minutos de inactividad

---

## Solucion de Problemas Comunes

### Error: "org.postgresql.Driver not found"
- Verificar que Maven haya descargado las dependencias
- Ejecutar: `mvn clean install`

### Error: "Connection refused"
- Verificar que PostgreSQL este corriendo
- Verificar puerto (5432) y credenciales en DBConnection.java

### Error: "404 - Servlet not found"
- Verificar que el WAR este desplegado correctamente en Tomcat
- Limpiar y reconstruir el proyecto

### Paginas sin estilo CSS
- Verificar que la carpeta `assets` este en `src/main/webapp/`
- Limpiar cache del navegador (Ctrl+F5)

---

## Autor

Proyecto desarrollado para APEC - Universidad
Sistema de Gestion de Biblioteca Universitaria

---

## Licencia

Proyecto academico - Universidad APEC
