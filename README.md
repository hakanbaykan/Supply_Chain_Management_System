# Supply Chain Management System

A Java Swing desktop application that simulates a four-stage supply chain. Raw-material producers make materials, factories buy them and turn them into products (creating byproducts along the way), markets stock those products, and customers buy them. Each participant has its own balance, stock, and capacity limits, and every sale pays the seller.

```mermaid
flowchart LR
    P["Raw Material Producers"] -->|raw materials| F["Factories"]
    F -->|products| M["Markets"]
    M -->|products| C["Customers"]
    F -.->|byproducts, destroyed for a fee| W["Disposal"]
```

## Features

**Raw Material Producers**
- Add producers with a name, a production cost per unit, a selling price, a capacity, and an initial fund.
- Produce raw material. Each unit costs the producer's per-unit cost, and stock can't exceed capacity.

**Factories**
- Add factories with a name, an initial balance, and a capacity (the most raw material the factory can hold at once).
- Buy raw material from any producer that has stock, at that producer's selling price. Each factory keeps its own raw-material stock.
- Create product designs. A design names the product and its price (the *Product Cost* field, which is what markets pay). It also sets the raw material each unit uses and how much, and the byproduct each unit creates (name, amount per unit, and disposal cost). Design names are unique within a factory.
- Produce products from a design. This uses up raw material and creates byproducts. Repeat runs add to the same product and byproduct.
- Destroy byproducts. Each unit destroyed costs its disposal cost.
- View the factory's raw materials, products, and byproducts.

**Markets**
- Add markets with a name and an initial balance.
- Buy products from any factory's stock at the design's product price.
- Set a retail price for each product in stock. A new product starts at the price the market paid for it.

**Customers**
- Add and delete customers. Each has a name and an initial balance.
- Shop by choosing a market and one of its products, at that market's retail price.
- View purchased items and the remaining balance.

Every form checks its input. It rejects empty names and invalid numbers, and amounts and prices must be positive. When stock, capacity, or balance is too low, the action is refused with a message and nothing changes.

## How money and goods move

| Action | Who pays | Paid to | Price per unit | Limited by |
|---|---|---|---|---|
| Produce raw material | Producer | (production cost) | Producer's cost | Producer's capacity and fund |
| Buy raw material | Factory | Producer | Producer's selling price | Producer's stock, factory's capacity and balance |
| Produce product | (no cost) | | Uses the design's *input amount* of raw material per unit | Factory's raw material |
| Destroy byproduct | Factory | (disposal cost) | Byproduct's disposal cost | Byproduct amount, factory's balance |
| Stock product | Market | Factory | Design's product price | Factory's product stock, market's balance |
| Buy product | Customer | Market | Market's retail price | Market's stock, customer's balance |

Money only leaves the simulation through production and disposal costs, or when a customer is deleted with their balance. Every purchase moves money from the buyer to the seller.

## Getting started

### Requirements

- JDK 16 or newer, because the code uses pattern matching for `instanceof`. The project was built with JDK 21.
- No external libraries. It uses only the standard library (`javax.swing`, `java.awt`).

### Run from the command line

From the project root:

```bash
javac -d out src/*.java
java -cp out Main
```

### Run in IntelliJ IDEA

1. Open the project folder. IntelliJ picks up `Project1.iml`.
2. If IntelliJ asks for an SDK, choose JDK 21 under **File → Project Structure → Project**.
3. Run `Main.java`.

## Walkthrough

Each stage needs something from the stage before it, so work through them in this order. The values below are only examples.

1. **Raw Material Producers → Add New Producer.** Enter `Iron Mine`, cost `2`, selling price `5`, capacity `100`, initial fund `1000`. Select it, click **Edit Producer**, and produce `50` units.
2. **Factories → Add New Factory.** Enter `Steel Works`, initial balance `1000`, capacity `100`. Select it and click **Edit Factory**. Choose `Iron Mine`, enter amount `20`, and click **Buy**. Iron Mine is paid 100.
3. **Create Design.** Product Name `Steel Beam`, Product Cost `30`, Byproduct Name `Slag`, Byproduct Amount `1`, Byproduct Cost `2`. Choose `Iron Mine` as the input and set Input Amount `2`. Click **Add Input**, then **Save Design**, which returns you to the factory.
4. **Produce Product.** Choose `Steel Beam` and produce `5`. This uses 10 Iron Mine units and creates 5 Steel Beams and 5 units of Slag. You can then use **Destroy Byproduct** to dispose of the Slag.
5. **Markets → Add New Market.** Enter `City Market` with balance `500`. Select it and click **Edit Market**. Choose `Steel Beam (Steel Works)`, buy `3`, then pick it under **Market Stock** and set a retail price such as `45` with **Update Price**.
6. **Customers → Add New Customer.** Enter `Alice` with balance `200`. Select her, click **Edit Customer**, then **Shop**. Choose `City Market` and `Steel Beam`, and buy `2`. **View Inventory** shows what she owns.

> **Navigation tip:** move between screens with the in-app **Back** buttons. Closing a main screen with the title-bar close button quits the whole application. Closing one of the "Add New…" forms only closes that form.

## Architecture

```
src/
├── Main.java                 Entry point; opens the main menu
├── BaseWindow.java           Main menu (Producers / Factories / Markets / Customers)
├── DataStore.java            In-memory lists of producers, factories, markets, customers
├── NumberInput.java          Number parsing shared by every form
│
├── Producer.java  Factory.java  Design.java  Product.java
├── Byproduct.java  Market.java  Customer.java          Domain models
│
├── RMPWindow, AddProducerWindow, EditProducerWindow          Producer screens
├── FactoryWindow, AddFactoryWindow, EditFactoryWindow,
│   CreateDesign, ProduceProduct, DestroyByproduct, Inventory Factory screens
├── MarketWindow, AddMarketWindow, EditMarketWindow           Market screens
├── CustomerWindow, AddCustomerWindow, EditCustomerWindow,
│   ShoppingWindow, CustomerInventory                         Customer screens
│
└── *Listener / *Action / RawMaterialSelector / RawboxDesign   Event handlers
```

- **One `JFrame` per screen, each paired with an `ActionListener`.** For example, `RMPWindow` is handled by `RMPActionListener` and `EditFactoryWindow` by `EditFactoryListener`. The listener checks the input, updates the models, and moves to the next screen by closing the current frame and opening a new one.
- **Each participant owns its stock.** A `Factory` holds its own raw materials, designs, products, and byproducts. A `Market` holds its own stock with a retail price per item, and a `Customer` holds the items they bought. A `Product` remembers which factory made it, so the same product from two factories stays separate.
- **State lives only in memory.** Nothing is saved to disk, so all data is lost when the application closes.
