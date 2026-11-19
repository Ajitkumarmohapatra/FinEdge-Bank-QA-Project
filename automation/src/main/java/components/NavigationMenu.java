package components;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import base.BasePage;

public class NavigationMenu extends BasePage {

    private By institutionMenu =
            By.xpath("//a[contains(@class,'tab-link') and contains(.,'Institution')]");

    private By clientsMenu =
            By.xpath("//span[normalize-space()='Clients']");

    public void clickInstitution() {

        wait.until(
            ExpectedConditions.elementToBeClickable(institutionMenu)
        ).click();
    }

    public void clickClients() {

        wait.until(
            ExpectedConditions.elementToBeClickable(clientsMenu)
        ).click();
    }
}