import { PWBasePage } from "./PWBasePage";
import {Locator,Page,expect} from "@playwright/test"
import {AccountLogoutPage} from "./AccountLogoutPage";

export class AccountPage extends PWBasePage{
    private logoutLink : Locator;
    private accountHeaderLink :Locator;

    constructor(page : Page){
        super(page);
        this.accountHeaderLink = page.getByRole('link',{name:'Edit your account information'});
        this.logoutLink = page.getByRole('link',{name:'Logout'})
    }
    async logOutAccount():Promise<AccountLogoutPage>{
        await expect(this.accountHeaderLink).toBeVisible();
        await this.logoutLink.click();
        return new AccountLogoutPage(this.page);
    }

}