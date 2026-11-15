Checkout system

Level 1:
Order - 
members: productName, unitPrice, quantity
methods: computeTotal(), printReceipt()
Problems: didnt created interface, order manage too much and 

Level 2: 
types of line items, types of compute

Level 3:
- bundle - 3 cables for 10.00
- coupon - coupon -5.00 (appears on receipt)
- new feature for order: most expensive item

The test: can every LineItem be used anywhere a LineItem is expected, without surprises? 
If you find yourself writing a method that returns null, throws UnsupportedOperationException,
or returns a fake value for some implementer, that’s a sign the design needs to change.

Send: your code, plus the same two lines, plus a third: if you changed the LineItem interface, what did you change and why?