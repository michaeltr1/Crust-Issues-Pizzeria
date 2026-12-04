# Crust Issues Pizzeria

A console point-of-sale (POS) app for a custom pizza shop, written in Java. Customers can build custom pizzas, add drinks and garlic knots, review their order, and get a saved receipt.

## Features
- Home screen with **New Order** and **Exit**
- Order screen: add pizza, add drink, add garlic knots, checkout, or cancel
- Build a custom pizza one at a time:
  - 3 sizes (Personal 8", Medium 12", Large 16")
  - 4 crusts (thin, regular, thick, cauliflower)
  - Meats, cheeses, and regular toppings, with an **extra** option for each
  - Sauces, sides, and stuffed crust
- Drinks in 3 sizes with a flavor choice
- Garlic knots, ordered by quantity
- Checkout screen shows every item, its price, and the order total
- Empty orders are blocked from checking out
- Every confirmed order is saved as its own receipt in the `receipts` folder (`yyyyMMdd-HHmmss.txt`)

## How to run
1. Clone the repo
2. Open it in IntelliJ (Java 17 or newer)
3. Run `Program.java`
4. Follow the menus by typing the number of your choice

Receipts appear in the `receipts` folder in the project root.

## Screenshots

### Home screen
![Logo Main Menu](IMAGES/Logo%20Main%20Menu.png)

### Building a pizza
![Adding Pizzas Size and Meats](IMAGES/Adding%20Pizzas%20Size%20and%20Meats.png)
![Adding Cheese and Toppings](IMAGES/Adding%20Cheese%20and%20Toppings.png)
![Adding Sauces Sides and Stuffed Crust](IMAGES/Adding%20Sauces%20Sides%20and%20Stuffed%20Crust.png)

### Drinks and garlic knots
![Added Drinks and Drink Flavors](IMAGES/Added%20Drinks%20and%20Drink%20Flavors.png)
![Adding Garlic Knots](IMAGES/Adding%20Garlic%20Knots.png)

### Current order
![Current Orders](IMAGES/Current%20Orders.png)

### Checkout and receipt
![Checkout Process With Reciept Saved](IMAGES/Checkout%20Process%20With%20Reciept%20Saved.png)
![Receipt Log](IMAGES/Receipt%20Log.png)

### Other cases
![Soda Only Order](IMAGES/Soda%20Only%20Order.png)
![Checkout Refusal No Items Added](IMAGES/Checkout%20Refusal%20No%20Items%20Added.png)
![Cancel Order of 72 Garlic Knots](IMAGES/Cancel%20Order%20of%2072%20Garlic%20Knots.png)

## Pricing
| | Personal 8" | Medium 12" | Large 16" |
|---|---|---|---|
| Base pizza | $8.50 | $12.00 | $16.50 |
| Meat | $1.00 | $2.00 | $3.00 |
| Extra meat | +$0.50 | +$1.00 | +$1.50 |
| Cheese | $0.75 | $1.50 | $2.25 |
| Extra cheese | +$0.30 | +$0.60 | +$0.90 |

- Regular toppings, sauces, and sides are included
- Drinks: Small $2.00, Medium $2.50, Large $3.00
- Garlic knots: $1.50 per order

The price sheet doesn't list a price for stuffed crust, so it is free. An "extra" meat or cheese is charged the normal price plus the extra price.

## How the code is organized
- **`Saleable`** (interface): `Pizza`, `Drink`, and `GarlicKnots` implement it, so one list can hold all of them.
- **`Topping`, `Meat`, `Cheese`**: `Meat` and `Cheese` extend `Topping` and override `getPrice`.
- **Enums**: `PizzaSize`, `Crust`, and `DrinkSize` hold the fixed choices and prices.
- **`OrderDetails`**: holds the items, the total, and the checkout and receipt text.
- **`ReceiptManager`**: saves the receipt file.
- **`CustomerTerminal`**: all the screens and menus.
- **`Program`**: starts the app.
- **Streams** are used in `Pizza` to total meat, cheese, and topping prices.

## Class diagram
![Class diagram](IMAGES/CrustIssuesPizzeriaUML.png)

## Author
Michael T
