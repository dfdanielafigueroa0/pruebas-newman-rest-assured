
- Qué es una API REST.

Las API REST son una forma estándar de la industria para  que los servicios web envíen y reciban datos. Utilizan métodos de solicitud HTTP para facilitar el ciclo de solicitud-respuesta y, por lo general, transfieren datos mediante JSON y, más raramente, HTML, XML u otros formatos.

- Componentes principales de una API REST.

Verbos HTTP, que permiten identificar el tipo de acción que se está realizando en la petición, siendo los principales: GET, POST, PUT, PATCH, DELETE

Get: permite obtención de datos o lectura de recursos sin modificarlos, generalmente usado en la navegación web.

Post: Permite la creación y almacenamiento de recursos. Siempre incluyen información en el cuerpo de la solicitud.

Put: se utiliza para reemplazar por completo un recurso 
existente en la base de datos, enviando toda la nueva representación 
del mismo.

Patch: En los casos donde se desea modificar solo una parte específica del 
recurso, se recomienda usar el método PATCH, que está  destinado a actualizaciones parciales.

Delete: permite la eliminación de recursos. No requiere enviar un cuerpo con 
datos, ya que la identificación del recurso se hace mediante la URI

- Buenas prácticas de diseño de API REST.

Las URIs se deben representar con sustantivos, no verbos. Los verbos están implícitos en el método HTTP. También es recomendable usar dichos sustantivos en plural: /books en lugar de /book

Las URIs deben ser claras, legibles y jerárquicas para representar mejor las relaciones entre recursos, evitando anidar más de 2-3 niveles si no es necesario.

Se debe utilizar correctamente los métodos HTTP así como devolver los códigos apropiados como respuesta a cada transacción y error recibido. Los errores preferentemente deben ser devueltos en formato JSON con mensajes claros

Usar formatos estándar como JSON con estructuras claras y campos bien nombrados

Tomar en consideración las medidas de seguridad como proteger rutas sensibles con JWT o OAuth2

- Identificar y describir las amenazas de seguridad comunes en APIs y las buenas
prácticas para mitigar estos riesgos. Debes implementar al menos un mecanismo
de autenticación en las pruebas (API Key, Token, JWT, o Autenticación Básica).

Las APIs están expuestas a riesgos como:

Inyección de código → se mitiga con validación de entradas y consultas preparadas.

Accesos no autorizados → se evita con autenticación segura (JWT, API Keys).

Exposición de datos sensibles → limitar atributos en respuestas y aplicar principio de mínima exposición.

Fuerza bruta → usar rate limiting y bloqueo de intentos.

Falta de cifrado → siempre usar HTTPS.


En las pruebas se utilizó JWT (JSON Web Token):

El cliente obtiene un token al iniciar sesión.

El servidor valida el token y concede acceso solo si es válido y vigente.