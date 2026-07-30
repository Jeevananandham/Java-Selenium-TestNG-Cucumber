Feature: Login Data Driven Testing

Scenario Outline: Validate login with multiple users

Given User opens login page
When User enters username "<username>" and password "<password>"
Then User should see login result "<result>"

Examples:
| username | password | result  |
| standard_user | secret_sauce | success |
| locked_user   | secret_sauce | fail    |
| problem_user  | secret_sauce | success |