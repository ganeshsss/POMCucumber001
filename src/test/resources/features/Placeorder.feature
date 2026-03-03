Feature:
Place order

Background:
User Login
Given User is on login Page
When User enters "standard_user" and "secret_sauce"
Then User should be on Home page

#add multiple items using scenaro outline
Scenario:
Add Item to cart
Given User should be on Home page
When User add item to cart
Then Item must be added


Scenario:
Checkout Order
Given User is on cart page
When User do checkout
Then Should navigate to Checkot page

#delete an item using datatable as maps
Scenario:
Delete an Item
Given Cart must have items
When User delete an item
Then Should delete item from cart


