Feature: Login functionality


Scenario Outline: Verify login functionality

Given User launches SauceDemo application
When User logs in using"<TestCaseID>"
Then Verify the login result for"<TestCaseID>"


Examples:

|TestCaseID|
|TC001|
|TC002|
|TC003|
#|TC004|