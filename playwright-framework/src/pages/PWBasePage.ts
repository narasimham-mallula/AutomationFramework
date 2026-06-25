import { Page } from '@playwright/test';

export class PWBasePage {

    protected page: Page;

    constructor(page: Page) {
        this.page = page;
    }
}   