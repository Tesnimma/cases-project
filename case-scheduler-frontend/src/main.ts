import { enableProdMode } from '@angular/core';
import { platformBrowserDynamic } from '@angular/platform-browser-dynamic';

import { AppModule } from './app/app.module';
import { environment } from './environments/environment';

import { locale, loadMessages } from 'devextreme/localization';
import arMessages from 'devextreme/localization/messages/ar.json';

locale('ar');
loadMessages(arMessages);

if (environment.production) {
  enableProdMode();
}

platformBrowserDynamic().bootstrapModule(AppModule)
  .catch(err => console.error(err));
