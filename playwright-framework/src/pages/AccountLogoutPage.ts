import { HomePage } from "./HomePage";
import { PWBasePage } from "./PWBasePage";
import {Locator,Page} from "@playwright/test"

export class AccountLogoutPage extends PWBasePage{
    private continueLogout : Locator;

    constructor(page : Page){
        super(page);
        this.continueLogout = page.getByRole("link",{name:'Continue'})
    }
    async clickOnContinueLogout():Promise<HomePage>{
        await this.continueLogout.click();
        return new HomePage(this.page);
    }

}