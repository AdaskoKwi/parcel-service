import {ParcelStatus} from './union-types/ParcelStatus';
import {ParcelSize} from './union-types/ParcelSize';

export interface Parcel {
    id: string
    size: ParcelSize,
    sender: string,
    receiver: string,
    isFragile: boolean,
    status: ParcelStatus,
}
