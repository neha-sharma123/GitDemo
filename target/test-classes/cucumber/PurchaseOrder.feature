@tag
Feature: Purchase the order from Ecommerce Website

Background:
Given I landed on Ecommerce Page

@tag1
Scenario Outline: Positive test of Submitting the order

	Given Logged in with username <name> and password <password>
	When I add <productName> to cart
	And Checkout <productName> and submit the orderder
Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage

Examples:
| name         | password   | productName |
| nn@gmail.com | Friend@123 | ZARA COAT 3 |
