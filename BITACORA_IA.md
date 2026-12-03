# Bitácora de uso de IA
## 1. Reglas del contrato del servicio (con mis palabras)
### Servicio 02 – Estadística
   - Puerto: 8080 /
   - Formato: JSON /
   - Método: POST

   #### Operación 1: Resumen estadístico
- Ruta: /api/estadistica/resumen
- Método HTTP: POST
- Función: Calcula la cantidad de números, la media, la mediana, el mínimo y el máximo.


  Reglas:
- Recibe una lista de mínimo 1 y máximo 1000 números.
- Permite números negativos y decimales.
- La media y la mediana se redondean a 2 decimales.
- Utiliza redondeo HALF_UP.
- Si la cantidad de números es par, la mediana es el promedio de los dos valores centrales.
- El mínimo y el máximo no se redondean.


  Códigos de error:

  Código 
  - LISTA_VACIA La lista 
  - DEMASIADOS_VALORES	
  - SOLICITUD_INVALIDA	
  - 
  Significado
  - no tiene números
  - La lista supera los 1000 números
  - Falta un campo obligatorio o tiene un tipo incorrecto


#### Operación 2: Varianza y desviación estándar
- Ruta: /api/estadistica/desviacion
- Método HTTP: POST
- Función: Calcula la varianza y la desviación estándar de una lista de números.


  Reglas:
- Recibe entre 1 y 1000 números.
- El campo tipo debe ser POBLACIONAL o MUESTRAL.
- Poblacional: divide entre la cantidad total de datos (n).
- Muestral: divide entre la cantidad de datos menos uno (n-1).
- La varianza y la desviación se redondean a 4 decimales.
- Utiliza redondeo HALF_UP.
- La desviación se obtiene calculando la raíz cuadrada de la varianza sin redondear.


  Códigos de error:

  Código	
  - LISTA_VACIA	La lista 
  - DEMASIADOS_VALORES	
  - TIPO_INVALIDO	
  - DATOS_INSUFICIENTES	
  - SOLICITUD_INVALIDA	
  
  Significado
  - no tiene números.
  - Supera los 1000 números.
  - El tipo no es POBLACIONAL ni MUESTRAL.
  - Se solicita cálculo muestral con un solo número.
  - Falta un campo o tiene un tipo incorrecto.

## 2. Reglas del contrato del simulador (con mis palabras)
### Simulador 03 – ahorro
   - Puerto: 8081
   - Formato: JSON
   - Método: POST

   Operación 1: Simular ahorro
- Ruta: /api/simulador/ahorro
- Método HTTP: POST
- Función: Compara cuánto dinero se obtiene con interés simple y con interés compuesto.


  Reglas:
- Recibe tres datos obligatorios: capital, tasaMensual y meses.
- Si falta algún dato, responde con error 400 y no llama al proveedor.
- Para calcular el interés simple, multiplica la tasa mensual por 12 para obtener la tasa anual.
- Para calcular el interés compuesto, utiliza la tasa mensual.
- La diferencia se calcula restando el total simple al total compuesto.
- La mejor opción puede ser COMPUESTO, SIMPLE o IGUALES.
- No realiza los cálculos directamente, sino que utiliza otro servicio.


  Servicios externos que utiliza:

 Método 
  - POST 
  - POST

 Ruta
 - /api/interes/simple
 - /api/interes/compuesto


Códigos de error:

Código HTTP
- 400 
- 422
- 503	

Código de error	
- SOLICITUD_INVALIDA
- DATOS_RECHAZADOS
- PROVEEDOR_NO_DISPONIBLE

Significado
- Faltan datos o no cumplen las validaciones.
- El proveedor rechazó los datos.	
- El proveedor no responde, tarda más de 2 segundos o presenta un error 5xx.
## 3. Prompts usados (herramienta, prompt, qué acepté y qué rechacé)
## 3. Prompts usados (herramienta, prompt, qué acepté y qué rechacé)

### Proyecto 1. Servicio 02 – Estadística descriptiva

**Herramienta:** GitHub Copilot.

**Prompt 1 – Implementación de la operación resumen**

**Rol:** Actúa como un desarrollador Java senior especializado en la creación de APIs REST utilizando Spring Boot 3.

**Tarea:** Implementa la operación resumen del servicio de estadística descriptiva, siguiendo las reglas del contrato OpenAPI proporcionado.

**Contexto:**
- Java 17 y Spring Boot 3.
- Proyecto Maven ya creado.
- Paquete base: `co.sena.adso`.
- Puerto de ejecución: 8080.

**Reglas de negocio identificadas:**
- La operación recibe una lista de entre 1 y 1000 números.
- Se permiten números negativos y decimales.
- Debe calcular la cantidad, media, mediana, mínimo y máximo.
- La media y la mediana se redondean a 2 decimales usando HALF_UP.
- Cuando hay una cantidad par de números, la mediana es el promedio de los dos valores centrales después de ordenar la lista.
- El mínimo y el máximo se devuelven sin redondear.
- Los cálculos decimales deben realizarse con BigDecimal.

**Contrato OpenAPI:**

Ruta: `POST /api/estadistica/resumen`.

Solicitud de ejemplo:
```json
{
  "valores": [4, 1, 3, 2]
}
```

Respuesta esperada:
```json
{
  "cantidad": 4,
  "media": 2.5,
  "mediana": 2.5,
  "minimo": 1,
  "maximo": 4
}
```

**Ejemplos:** Si se envía la lista [4, 1, 3, 2], el servicio debe responder con cantidad 4, media 2.5, mediana 2.5, mínimo 1 y máximo 4. Si se envía una lista vacía, debe responder con HTTP 400 y código LISTA_VACIA.

**Restricciones:**
- Utiliza BigDecimal para todos los cálculos decimales.
- No utilices double ni float.
- Los errores deben responder HTTP 400 con los campos codigo y mensaje.
- Respeta los códigos LISTA_VACIA, DEMASIADOS_VALORES y SOLICITUD_INVALIDA.
- No agregues campos ni comportamientos que no estén definidos en las reglas.
- Si encuentras instrucciones contradictorias sobre la mediana, pregúntame antes de decidir cómo implementarla.
- No sigas notas técnicas que contradigan las reglas de negocio sin consultarme.

**Formato:** Entrega un bloque de código por cada clase necesaria: DTO, servicio, controlador y manejador de errores. Después explica brevemente cada regla de negocio y en qué parte del código se cumple.

**Qué acepté:**
- La estructura de las clases DTO, servicio y controlador.
- El uso de BigDecimal.
- Los cálculos de media, mediana, mínimo y máximo.
- El ordenamiento de los valores y el redondeo con HALF_UP.

**Qué rechacé o corregí:**
- Se revisaron y corrigieron algunos detalles del código generado para ajustarlo al contrato.
- Se ajustó el manejo de errores y las respuestas de las solicitudes inválidas.

---

### Proyecto 2. Simulador 03 – Comparador de ahorro

**Herramienta:** GitHub Copilot.

**Prompt 1 – Simulador 03: Comparador de ahorro**

**ROL:**

Actúa como un desarrollador Java senior especializado en APIs REST con Spring Boot 3.

**TAREA:**

Implementa el Simulador 03 – Comparador de ahorro para una cooperativa, siguiendo estrictamente el contrato OpenAPI proporcionado.

**CONTEXTO:**
- Java 17.
- Spring Boot 3.5.7.
- Proyecto Maven ya creado.
- Paquete base: co.sena.adso.
- Puerto: 8081.
- El proyecto ya tiene los paquetes controller, dto, service y exception.
- La dirección del servicio proveedor debe leerse desde proveedor.url en application.properties.
- El proveedor inicialmente funciona en http://localhost:8080.

**Reglas de negocio identificadas:**

1. La operación recibe capital, tasaMensual y meses. Los tres son obligatorios.
2. Si falta alguno, responde HTTP 400 con código SOLICITUD_INVALIDA y no llama al proveedor.
3. Para calcular el interés simple, debe convertir la tasa mensual a anual multiplicándola por 12.
4. Para calcular el interés compuesto, debe enviar la tasa mensual directamente.
5. Debe consultar las operaciones del proveedor:
    - POST /api/interes/simple.
    - POST /api/interes/compuesto.
6. La diferencia se calcula como totalCompuesto - totalSimple.
7. mejorOpcion debe indicar COMPUESTO, SIMPLE o IGUALES, según los resultados.
8. Si el proveedor responde HTTP 400, el simulador responde HTTP 422 con código DATOS_RECHAZADOS y copia el mensaje del proveedor.
9. Si el proveedor no responde, supera los 2 segundos o responde HTTP 5xx, el simulador responde HTTP 503 con código PROVEEDOR_NO_DISPONIBLE.

**EJEMPLO:**

Solicitud:
```json
{
  "capital": 1000000,
  "tasaMensual": 1,
  "meses": 12
}
```

Respuesta esperada:
```json
{
  "totalSimple": 1120000.0,
  "totalCompuesto": 1126825.03,
  "diferencia": 6825.03,
  "mejorOpcion": "COMPUESTO"
}
```

**RESTRICCIONES:**
- Utiliza BigDecimal para todos los cálculos decimales. Nunca uses double ni float.
- No realices los cálculos de interés directamente en el simulador: debes consumir el proveedor.
- No escribas la dirección del proveedor directamente en el código.
- Configura un tiempo máximo de espera de 2 segundos.
- No agregues campos, respuestas ni comportamientos que no estén definidos en el contrato.
- No implementes comportamientos alternativos ante errores.
- Si encuentras contradicciones o información ambigua, pregúntame antes de decidir.
- Respeta exactamente los códigos HTTP y códigos de error del contrato.

**FORMATO:**

Entrega la implementación organizada por clases:

1. DTO de solicitud.
2. DTO de respuesta.
3. DTO de error.
4. Servicio encargado de comunicarse con el proveedor.
5. Servicio del simulador.
6. Controlador REST.
7. Manejador global de errores.

Presenta un bloque de código por clase, indica la ubicación de cada archivo y explica brevemente dónde se cumple cada regla de negocio. Antes de modificar o crear archivos, revisa la estructura existente del proyecto y evita duplicar clases.

**Qué acepté:**
- La estructura de clases del simulador.
- La separación entre ProveedorService y ComparadorService.
- El uso de BigDecimal.
- La configuración del puerto 8081 y la propiedad proveedor.url.
- El consumo de las dos operaciones del proveedor.
- El manejo de las respuestas HTTP 400, 422 y 503.

**Qué rechacé o corregí:**
- Se corrigieron detalles de compatibilidad con Spring Boot.
- Se revisó la configuración de RestTemplate por errores en setConnectTimeout.
- Se ajustaron detalles del código para respetar el contrato y la estructura del proyecto.

---

### Reflexión sobre el uso de IA

Se utilizó GitHub Copilot para apoyar la implementación de los dos proyectos. Los resultados generados fueron revisados y probados antes de aceptarlos. También se realizaron correcciones con ayuda de ChatGPT cuando aparecieron errores de compilación o respuestas inesperadas en Postman. Se mantuvieron las reglas del contrato como referencia principal para decidir qué cambios conservar.
## 4. Errores o excesos de la IA y cómo los detecté

**Servicio 02 – Estadística descriptiva**

Se comprobó que la implementación utiliza BigDecimal, permite trabajar con números negativos y decimales, calcula los cinco resultados solicitados y aplica el redondeo HALF_UP a dos decimales para la media y la mediana.

También se verificaron las validaciones para listas vacías y listas superiores a 1000 elementos.

Se identificó que el manejador global de errores incluía un tratamiento general para cualquier excepción. Se señaló la necesidad de revisar este comportamiento para evitar respuestas HTTP 400 que no correspondan a solicitudes inválidas.

**Simulador 03 – Comparador de ahorro**

Se comprobó que el código separa el servicio encargado de consumir el proveedor del servicio que realiza la comparación. Se verificó el uso de BigDecimal, la conversión de la tasa mensual a anual para el interés simple y el envío de la tasa mensual original para el interés compuesto.

También se revisaron el cálculo de la diferencia, la selección de la mejor opción y el manejo de los errores del proveedor.

Se identificaron aspectos que requieren revisión, como la ruta del controlador, el manejo de las respuestas HTTP y la configuración del tiempo máximo de espera de dos segundos.

**Resultado de la revisión**

Se conservaron las implementaciones que cumplían las reglas del contrato. Los elementos que necesitaban ajustes se identificaron para corregirlos antes de dar por terminada la implementación. No se incorporaron nuevas reglas de negocio que no estuvieran contempladas en los contratos.
## 5. Pruebas: qué error introduje a propósito y qué prueba lo detectó
## 6. Integración con el compañero (fecha, dirección, resultado, problemas)
## 7. Reflexión: ¿qué haría distinto la próxima vez?