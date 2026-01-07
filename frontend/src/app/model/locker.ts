import {Slot} from './slot';

export interface Locker {
    id: number,
    status: string,
    location: string,
    parcels: [],
    slots: Slot[]
}
