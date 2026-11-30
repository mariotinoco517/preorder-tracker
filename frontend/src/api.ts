import type {
  ApiErrorBody,
  CreatePaymentRequest,
  CreatePreorderRequest,
  CreateStoreRequest,
  Payment,
  Preorder,
  Store,
  UpdatePreorderRequest,
} from './types.ts'

/** Thrown for any non-2xx response, carrying the backend's error message. */
export class ApiError extends Error {
  status: number
  fieldErrors: Record<string, string> | null

  constructor(status: number, message: string, fieldErrors: Record<string, string> | null) {
    super(message)
    this.status = status
    this.fieldErrors = fieldErrors
  }
}

async function request<T>(path: string, init?: RequestInit): Promise<T> {
  const response = await fetch(path, {
    ...init,
    headers: { 'Content-Type': 'application/json', ...init?.headers },
  })

  if (!response.ok) {
    let body: ApiErrorBody | null = null
    try {
      body = (await response.json()) as ApiErrorBody
    } catch {
      // Not JSON (e.g. backend not running -> Vite proxy error page)
    }
    const fieldText = body?.fieldErrors
      ? ': ' + Object.entries(body.fieldErrors).map(([field, msg]) => `${field} ${msg}`).join(', ')
      : ''
    throw new ApiError(
      response.status,
      (body?.message ?? `Request failed (${response.status})`) + fieldText,
      body?.fieldErrors ?? null,
    )
  }

  // 204 No Content (DELETE) has no body to parse
  if (response.status === 204) {
    return undefined as T
  }
  return (await response.json()) as T
}

export const api = {
  listStores: () => request<Store[]>('/api/stores'),
  createStore: (body: CreateStoreRequest) =>
    request<Store>('/api/stores', { method: 'POST', body: JSON.stringify(body) }),

  listPreorders: () => request<Preorder[]>('/api/preorders'),
  getPreorder: (id: number) => request<Preorder>(`/api/preorders/${id}`),
  createPreorder: (body: CreatePreorderRequest) =>
    request<Preorder>('/api/preorders', { method: 'POST', body: JSON.stringify(body) }),
  updatePreorder: (id: number, body: UpdatePreorderRequest) =>
    request<Preorder>(`/api/preorders/${id}`, { method: 'PUT', body: JSON.stringify(body) }),
  deletePreorder: (id: number) => request<void>(`/api/preorders/${id}`, { method: 'DELETE' }),

  listPayments: (preorderId: number) => request<Payment[]>(`/api/preorders/${preorderId}/payments`),
  addPayment: (preorderId: number, body: CreatePaymentRequest) =>
    request<Payment>(`/api/preorders/${preorderId}/payments`, {
      method: 'POST',
      body: JSON.stringify(body),
    }),
}

export function errorMessage(err: unknown): string {
  return err instanceof Error ? err.message : String(err)
}
