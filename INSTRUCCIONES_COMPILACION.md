# INSTRUCCIONES CRITICAS DE COMPILACION Y DESPLIEGUE


## PASO 1: Limpia el proyecto

```bash
mvn clean
```

## PASO 2: Compila el proyecto

```bash
mvn compile
```

## PASO 3: Empaqueta el WAR

```bash
mvn package
```

El archivo WAR se generará en: `target/P2-biblioteca-apec.war`

## PASO 4: Configuración en IntelliJ IDEA

### 4.1 Configurar Artifact

1. Ve a **File > Project Structure** (Ctrl+Alt+Shift+S)
2. Selecciona **Artifacts** en el panel izquierdo
3. Haz clic en **+** y selecciona **Web Application: Exploded > From Modules**
4. Selecciona el módulo **P2-biblioteca-apec**
5. Asegúrate que el nombre sea: **P2-biblioteca-apec:war exploded**
6. En "Output directory" debe aparecer: `target/P2-biblioteca-apec`
7. Clic en **Apply** y **OK**

### 4.2 Configurar Tomcat

1. Ve a **Run > Edit Configurations**
2. Haz clic en **+** y selecciona **Tomcat Server > Local**
3. Pestaña **Server**:
   - **Name**: Tomcat 10.1.46
   - **Application server**: Selecciona la ubicación de Tomcat 10.1.46
   - **HTTP port**: 8080
   - **VM options**: (deja en blanco)
   - **On Update action**: Redeploy
   - **On frame deactivation**: Update classes and resources

4. Pestaña **Deployment**:
   - Haz clic en **+** > **Artifact**
   - Selecciona **P2-biblioteca-apec:war exploded**
   - **Application context**: `/P2_biblioteca_apec_war` (IMPORTANTE: usa exactamente este nombre)

5. Clic en **Apply** y **OK**

## PASO 5: Build del Artifact

1. Ve a **Build > Build Artifacts**
2. Selecciona **P2-biblioteca-apec:war exploded**
3. Clic en **Build**

## PASO 6: Inicia Tomcat

1. Selecciona la configuración de Tomcat en el dropdown
2. Haz clic en el botón **Run** (triángulo verde)
3. Espera a que Tomcat inicie completamente
4. La consola debe mostrar: `Server startup in [XXXX] milliseconds`

## PASO 7: Accede a la aplicación

URL: `http://localhost:8080/P2_biblioteca_apec_war/`

## URLs de los módulos:

- Login: `http://localhost:8080/P2_biblioteca_apec_war/login`
- Registro: `http://localhost:8080/P2_biblioteca_apec_war/registro`
- Usuarios: `http://localhost:8080/P2_biblioteca_apec_war/usuarios`
- Libros: `http://localhost:8080/P2_biblioteca_apec_war/libros`
- Autores: `http://localhost:8080/P2_biblioteca_apec_war/autores`
- Editoras: `http://localhost:8080/P2_biblioteca_apec_war/editoras`
- Idiomas: `http://localhost:8080/P2_biblioteca_apec_war/idiomas`
- Ciencias: `http://localhost:8080/P2_biblioteca_apec_war/ciencias`
- Prestamos: `http://localhost:8080/P2_biblioteca_apec_war/prestamos`

## VERIFICACIÓN DE QUE LOS SERVLETS ESTÁN CARGADOS

1. Abre la consola de Tomcat en IntelliJ
2. Busca líneas como:
   ```
   INFO: Deploying web application directory...
   INFO: Deployment of web application directory ... has finished
   ```

3. Si NO ves errores sobre "Servlet not found" o "404", los Servlets están correctamente cargados

## SOLUCIÓN ALTERNATIVA: Despliegue Manual

Si IntelliJ no funciona correctamente:

1. Compila el WAR: `mvn clean package`
2. Copia `target/P2-biblioteca-apec.war` a `[TOMCAT_HOME]/webapps/`
3. Inicia Tomcat desde: `[TOMCAT_HOME]/bin/startup.bat` (Windows) o `startup.sh` (Linux/Mac)
4. Accede a: `http://localhost:8080/P2-biblioteca-apec/`

## PROBLEMAS COMUNES

### Problema: "404 - Servlet not found"
**Solución**:
1. Verifica que el archivo `web.xml` esté en `src/main/webapp/WEB-INF/web.xml`
2. Ejecuta `mvn clean package`
3. Rebuild Artifact en IntelliJ
4. Restart Tomcat

### Problema: "Class not found"
**Solución**:
1. Verifica que las clases Java estén compiladas: `mvn compile`
2. Verifica que `target/classes` contenga los archivos `.class`
3. Rebuild Project en IntelliJ (Build > Rebuild Project)

### Problema: "Cannot connect to database"
**Solución**:
1. Verifica que PostgreSQL esté corriendo
2. Verifica las credenciales en `DBConnection.java`:
   - URL: `jdbc:postgresql://localhost:5432/2biblioteca_apec`
   - User: `postgres`
   - Password: `123456`
3. Ejecuta el script `database/schema.sql`

### Problema: "No suitable driver found"
**Solución**:
1. Verifica que el driver PostgreSQL esté en `pom.xml`
2. Ejecuta `mvn clean install` para descargar dependencias
3. Verifica que `target/P2-biblioteca-apec/WEB-INF/lib/` contenga `postgresql-42.7.1.jar`

## VALIDACIÓN FINAL

Para confirmar que todo funciona:

1. Abre: `http://localhost:8080/P2_biblioteca_apec_war/`
2. Debes ver la página de inicio con botones "Ingresar" y "Registrarse"
3. Haz clic en "Ingresar"
4. Login con: cedula `001-0123456-7`, password `admin123`
5. Debes ver el Dashboard del Bibliotecario
6. Haz clic en cualquier botón "Gestionar"
7. Si se abre la página sin error 404, todo está funcionando correctamente
