import { Page, Locator } from '@playwright/test';

export class DashboardPage {
  readonly page: Page;
  readonly profileMenu: Locator;
  readonly logoutLink: Locator;
  readonly pageTitle: Locator;
  readonly logoutButton: Locator;

  constructor(page: Page) {
    this.page = page;
    this.profileMenu = page.locator('.oxd-userdropdown-tab');
    this.logoutLink = page.locator('a:has-text("Logout")');
    this.pageTitle = page.locator('.oxd-topbar-header-breadcrumb > h6');
    this.logoutButton = page.locator('button[type="submit"]');
  }

  async isProfileMenuVisible() {
    return this.profileMenu.isVisible();
  }

  async getPageTitle() {
    return this.page.title();
  }

  async openProfileMenu() {
    await this.profileMenu.click();
  }

  async clickLogout() {
    await this.logoutLink.click();
  }
}
