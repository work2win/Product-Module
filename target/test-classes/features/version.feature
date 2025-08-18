Feature: Retrieve application version

        Scenario: Client retrieves version information
          When the client calls /version
          Then the client receives status code of 200
          And the client receives server version "1.0"