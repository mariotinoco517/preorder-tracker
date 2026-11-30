// These mirror the backend DTO records. Keep them in sync when you change a DTO.
// Money comes back from Spring as a JSON number (BigDecimal -> number). Only display it; never do money
// math in the browser. The backend computes amountPaid / amountDue.

export type PreorderStatus = 'PENDING' | 'PAID_OFF' | 'ARRIVED' | 'CANCELLED'

export const STATUSES: PreorderStatus[] = ['PENDING', 'PAID_OFF', 'ARRIVED', 'CANCELLED']

export interface Store {
  id: number
  name: string
  website: string | null
}

export interface Preorder {
  id: number
  itemName: string
  storeId: number
  storeName: string
  totalPrice: number
  amountPaid: number
  amountDue: number
  expectedArrival: string | null // ISO date "2027-03-15"
  status: PreorderStatus
}

export interface Payment {
  id: number
  amount: number
  paidOn: string
}

export interface CreateStoreRequest {
  name: string
  website: string
}

export interface CreatePreorderRequest {
  itemName: string
  totalPrice: string // sent as a string so no floating-point rounding happens before Spring parses it into BigDecimal
  expectedArrival: string | null
  storeId: number
}

export interface UpdatePreorderRequest {
  itemName: string
  totalPrice: string | number
  expectedArrival: string | null
  status: PreorderStatus
}

export interface CreatePaymentRequest {
  amount: string
  paidOn: string
}

/** Matches the backend's ErrorResponse record. */
export interface ApiErrorBody {
  status: number
  error: string
  message: string
  fieldErrors: Record<string, string> | null
}
