Feature: Rejestracja
    Scenario: Rejestracja z poprawnym email i haslem
        Given Uzytkownik znajduje sie na stronie glownej sklepu
        When Przejscie do strony My Account
        And Wprowadzamy poprawne dane do formularza rejestracji
        Then Uzytkownik zostaje przekierowany do strony My Account
        But Nie jest widoczny formularz rejestracji uzytkownika

