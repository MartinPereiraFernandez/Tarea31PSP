# Tarea 31 PSP - Martín Pereira



## Capturas: 

- 200 (Funciona - Éxito):  

![img_7.png](img_7.png)

- 404 (No existe):    

![img_4.png](img_4.png)  

- Mal escrito:  

![img_5.png](img_5.png)

- Tarda demasiado: 

![img_6.png](img_6.png)


### Declaración de uso de la IA:  

No sabía como meterle un limite de 4 segundos, por lo que le mende la base de mi codigo a Claude y me ha explicado que se pone en la petición para que limite el tiempo a 4 segundos.
Asi estaba la linea de codigo antes de la petición:  

HttpRequest peticion = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();

Despues:  

HttpRequest peticion = HttpRequest.newBuilder().uri(URI.create(url)).GET().timeout(Duration.ofSeconds(4)).build();


No sabía como crear el html entonces le he pedido a Claude que me explicase como se hace.

![img.png](img.png)

Le he pedido que me genere los errores tambien los errores:  

![img_1.png](img_1.png)

He pedido que me de tambien los enlaces:    

![img_3.png](img_3.png)
