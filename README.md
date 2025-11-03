# 🏥 Clínica UTS — Sistema de Reserva de Citas Médicas

Proyecto académico desarrollado como parte del **Taller de Refactorización (Parte II)**.  
El objetivo es modernizar un sistema legacy que mezclaba la lógica en un solo servlet, aplicando **arquitectura en capas** con **JSF**, **DAO**, **Servicios** y **Transacciones JTA**.

---

## 🎯 Objetivo

Refactorizar el código original del sistema de citas médicas, separando responsabilidades en capas bien definidas y aplicando buenas prácticas de ingeniería de software.

---

## 🧩 Arquitectura por Capas

### 1. **Modelo (`edu.uts.clinica.model`)**

Define las entidades principales:

- **`Cita`** → contiene `id`, `cedulaPaciente`, `idMedico`, `fecha`, `hora`, `estado`.
- **`Medico`** → contiene `id`, `nombre`, `especialidad`.
- **`Especialidad`** → enum con valores `GENERAL` y `ESPECIALISTA`.

---

### 2. **Persistencia (`edu.uts.clinica.dao`)**

Acceso a la base de datos usando `@Resource` (JDBC con JNDI):

- **`CitaDAO`**
  
  - `guardar(Cita c, Connection con)`
  - `verificarDisponibilidad(String idMedico, LocalDate f, LocalTime h)`

- **`MedicoDAO`**
  
  - `obtenerPorId(String id)`
  - `listarTodos()`

Todas las conexiones usan:

```java
@Resource(lookup="jdbc/ClinicaDS")
private DataSource ds;
```

---

### 3. **Servicio (`edu.uts.clinica.service`)**

Contiene la lógica de negocio y manejo transaccional:

- **`CitaService`**
  - `reservarCita(String cedula, String idMedico, LocalDate fecha, LocalTime hora)`
  - Calcula el **precio** según la especialidad:
    - General → `$50.000`
    - Especialista → `$80.000`
  - Manejo transaccional con `@Resource UserTransaction utx`.

---

### 4. **Presentación (`edu.uts.clinica.controller`)**

Capa JSF que interactúa con el usuario:

- **`CitaController`**
  - `@Named @RequestScoped`
  - Inyecta `CitaService` y `MedicoDAO`.
  - Atributos: `cedula`, `idMedico`, `fecha`, `hora`, `mensaje`.
  - Métodos:
    - `procesarReserva()` → valida y reserva la cita.
    - `getMedicos()` → carga los médicos en el menú desplegable.
    - `getHoy()` → retorna la fecha mínima permitida en el selector.

---

### 5. **Facade (Opcional)**

- **`ClinicaFacade`**
  - Coordina `CitaService` y `NotificacionService` para enviar confirmaciones por correo.

---

## 🧠 Tecnologías Usadas

- **Java EE / Jakarta EE 10**
- **JSF 4.0**
- **JPA / JDBC**
- **GlassFish 7.0.24**
- **MySQL 8.x**
- **Bootstrap 5.3**
- **NetBeans 21**

---

## ⚙️ Configuración del Servidor (GlassFish)

1. Copiar el **driver JDBC** `mysql-connector-j-8.x.x.jar` a:
   
   ```
   glassfish/domains/domain1/lib/
   ```

2. Crear el **Connection Pool**:
   
   ```bash
   asadmin create-jdbc-connection-pool ^
     --restype javax.sql.DataSource ^
     --datasourceclassname com.mysql.cj.jdbc.MysqlDataSource ^
     --property user=admin:password=root123:serverName=localhost:portNumber=3306:databaseName=clinica:useSSL=false:allowPublicKeyRetrieval=true:serverTimezone=UTC ClinicaPool
   ```

3. Probar conexión:
   
   ```bash
   asadmin ping-connection-pool ClinicaPool
   ```

4. Crear el **JNDI DataSource**:
   
   ```bash
   asadmin create-jdbc-resource --connectionpoolid ClinicaPool jdbc/ClinicaDS
   ```

5. Confirmar en `persistence.xml`:
   
   ```xml
   <jta-data-source>jdbc/ClinicaDS</jta-data-source>
   ```

---

## 🧾 Base de Datos MySQL

```sql
CREATE DATABASE clinica CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE clinica;

CREATE TABLE medicos (
  id VARCHAR(10) PRIMARY KEY,
  nombre VARCHAR(100),
  especialidad ENUM('GENERAL','ESPECIALISTA')
);

CREATE TABLE citas (
  id INT AUTO_INCREMENT PRIMARY KEY,
  cedula_paciente VARCHAR(20),
  id_medico VARCHAR(10),
  fecha DATE,
  hora TIME,
  estado VARCHAR(20),
  FOREIGN KEY (id_medico) REFERENCES medicos(id)
);

INSERT INTO medicos VALUES
('M001','Dra. Carolina Suárez','GENERAL'),
('M002','Dr. Adrián Rivera','ESPECIALISTA');
```

---

## 💻 Interfaz de Usuario (JSF + Bootstrap)

### `index.xhtml`

Pantalla principal con acceso a la reserva.

### `reservar.xhtml`

Formulario completo con:

- Validaciones por campo.
- Inputs HTML5 (`type="date"`, `type="time"`).
- Retroalimentación visual con Bootstrap.
- Mensajes dinámicos del backend.

### `confirmacion.xhtml`

Muestra los datos y el precio final de la cita reservada.

---

## ✅ Funcionalidad Comprobada

- Registro de citas con validación de horario.
- Verificación automática de disponibilidad.
- Cálculo de precios según tipo de médico.
- Persistencia mediante conexión JNDI.
- Mensajes JSF de error y confirmación.

---

## 👩‍💻 Autora

**Angely Tatiana Osorio Sánchez**  
Estudiante de Programación — UTS Bucaramanga  
🗓️ Proyecto académico (Taller Refactorización — Parte II)

---

## 🧪 Ejecución

1. Ejecutar dominio GlassFish:
   
   ```bash
   asadmin start-domain domain1
   ```

2. Desplegar desde NetBeans:  
   `Run Project (F6)`

3. Acceder:
   
   ```
   http://localhost:8080/ClinicaCitas/
   ```

---

## 🏠 Pantalla de Inicio

![Pantalla de inicio](C:\Users\atoso\OneDrive%20-%20Unidades%20Tecnológicas%20de%20Santander\Documentos\NetBeansProjects\ClinicaCitas\images\index.png.png)

## 📅 Reserva de Cita

![Formulario de reserva](C:\Users\atoso\OneDrive%20-%20Unidades%20Tecnológicas%20de%20Santander\Documentos\NetBeansProjects\ClinicaCitas\images\reservar.png.png)

## ✅ Confirmación de Cita

![Confirmación exitosa](C:\Users\atoso\OneDrive%20-%20Unidades%20Tecnológicas%20de%20Santander\Documentos\NetBeansProjects\ClinicaCitas\images\confirmacion.png.png)

### ⚠️ Ejemplo de error de validación

Al intentar reservar una cita en un horario ocupado, el sistema muestra el mensaje:

![Error de horario no disponible](C:\Users\atoso\OneDrive%20-%20Unidades%20Tecnológicas%20de%20Santander\Documentos\NetBeansProjects\ClinicaCitas\images\errorhorario.png.png)
