import {User} from './user';

export interface Package {
    size: string,
    sender: User,
    receiver: User,
    isFragile: boolean,
    selectedLocker: any
}
