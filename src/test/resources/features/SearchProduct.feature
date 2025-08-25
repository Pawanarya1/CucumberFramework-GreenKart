Feature: Search Product functionality

Scenario Outline: product match on home and offer page
Given user is on the Greenkart Landing page
When user searched keyword <name> and extract the actual name of the product
Then user searched keyword <name> on offers page
And user validate the name matches in offers page and homepage

Examples:
|name	|
|Tom 	|
|Pot	|
|Broc  	|