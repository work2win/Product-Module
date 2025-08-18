Feature: Retrieve all user info

Scenario: Retrieve all user info
When the client calls /users
Then the client receives status code of 200
And the client receives all user info