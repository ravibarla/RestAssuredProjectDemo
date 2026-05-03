Feature: Validating All DMS API's
Scenario Outline: Verify if login is being Successful
	Given Login payload with "<username>" "<password>"
	When user calls "LoginAPI" with "POST" http request
	Then the API call got success with status code 200
	And "playerToken" is present in response body

Examples:
	| username   | password                          |
	| 7560000003 | 489a1b56e0796c1e152759db87fd8607 |
	| 7560000003 | 429a1b56e0796c1e152759db87fd8607 |