import {Slot} from './slot';
import {Parcel} from './parcel';
import {LockerStatus} from './union-types/LockerStatus';

export interface Locker {
    id: number,
    location: string,
    parcels: Parcel[],
    slots: Slot[],
    status: LockerStatus
}
