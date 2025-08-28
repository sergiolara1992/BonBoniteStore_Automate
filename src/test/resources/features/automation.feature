Feature: Comprar producto en Bon-Bonite

Scenario: Iniciar sesión y comprar un producto desde el menú
Given el usuario abre el sitio Bon-Bonite
When inicia sesión con sus credenciales
And navega a la categoria Zapatos
And selecciona un producto disponible
And lo agrega al carrito
Then finaliza el proceso de compra