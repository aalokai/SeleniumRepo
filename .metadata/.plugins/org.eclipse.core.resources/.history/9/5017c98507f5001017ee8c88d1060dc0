Feature: Check Title
	Background:
		Given Open the browser
		When User enters the URL

	Scenario: Check Logo
		Then User verifies the "Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus" title
		Then Click Create Account
	
	Scenario Outline:
		And Enter username'<SearchData>'
		Examples:
		|SearchData|
		|Apple|
		|Banana|
		
	Scenario Outline:
		And Enter mail'<SearchEmail>'
		Then User verifies the result
		Examples:
		|SearchEmail|
		|Appple123454321|
		|Banana123454321|