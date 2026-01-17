import {User} from './user';
import {PackageStatus} from './union-types/PackageStatus';
import {PackageSize} from './union-types/PackageSize';

export interface Package {
    id: string
    size: PackageSize,
    sender: User,
    receiver: User,
    isFragile: boolean,
    status: PackageStatus,
    selectedLocker: any
}
