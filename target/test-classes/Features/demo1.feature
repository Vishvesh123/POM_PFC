Feature: Check Title of the Application
Background:
        Given Open the browser
    	When User will enter the URL
    	
    @Smoke	
	Scenario: Check Title
    	Then user verifies the "Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus" title
    
   @System
   Scenario Outline:
      And User enters the '<UserName>' 
      Then User verifies the result
      Examples:
      |UserName|
      |Shailesh|
      |Suresh|
