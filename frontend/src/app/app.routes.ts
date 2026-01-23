import { Routes } from '@angular/router';
import {MainView} from './components/main-view/main-view';
import {TrackPackagePage} from './pages/track-package-page/track-package-page';
import {PackageInfoPage} from './pages/package-info-page/package-info-page';
import {SendPackagePage} from './pages/send-package-page/send-package-page';
import {CollectPackagePage} from './pages/collect-package-page/collect-package-page';
import {RedirectPackagePage} from './pages/redirect-package-page/redirect-package-page';

export const routes: Routes = [
    {path: '', component: MainView},
    {path: 'track', component: TrackPackagePage},
    {path: 'track/:parcelId', component: PackageInfoPage},
    {path: 'send', component: SendPackagePage},
    {path: 'collect', component: CollectPackagePage},
    {path: 'redirect/:parcelId', component: RedirectPackagePage}
];
