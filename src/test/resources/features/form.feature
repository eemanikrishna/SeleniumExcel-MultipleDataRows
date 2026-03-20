Feature: DemoQA Form Automation
 
Scenario: Fill form using specific row
  Given user opens the form website
  When user enters form details from excel with serial "5"
  And user submits the form
  Then form should be submitted successfully