import { useCallback, useEffect, useState, type FormEvent } from 'react'
import { api, errorMessage } from '../api.ts'
import { formatMoney, today } from '../format.ts'
import { STATUSES, type Payment, type Preorder, type PreorderStatus } from '../types.ts'

interface Props {
  preorderId: number
  onChanged: () => void
  onDeleted: () => void
}

export default function PreorderDetail({ preorderId, onChanged, onDeleted }: Props) {
  const [preorder, setPreorder] = useState<Preorder | null>(null)
  const [payments, setPayments] = useState<Payment[]>([])
  const [amount, setAmount] = useState('')
  const [paidOn, setPaidOn] = useState(today())
  const [confirmingDelete, setConfirmingDelete] = useState(false)
  const [error, setError] = useState<string | null>(null)

  const load = useCallback(async () => {
    try {
      const [p, pays] = await Promise.all([api.getPreorder(preorderId), api.listPayments(preorderId)])
      setPreorder(p)
      setPayments(pays)
    } catch (err) {
      setError(errorMessage(err))
    }
  }, [preorderId])

  useEffect(() => {
    void load()
  }, [load])

  async function handleAddPayment(event: FormEvent) {
    event.preventDefault()
    try {
      await api.addPayment(preorderId, { amount, paidOn })
      setAmount('')
      setError(null)
      await load()
      onChanged() // refresh the table's paid/due columns too
    } catch (err) {
      // An overpayment shows the backend's 409 message here
      setError(errorMessage(err))
    }
  }

  async function handleStatusChange(status: PreorderStatus) {
    if (!preorder) return
    try {
      await api.updatePreorder(preorderId, {
        itemName: preorder.itemName,
        totalPrice: preorder.totalPrice,
        expectedArrival: preorder.expectedArrival,
        status,
      })
      setError(null)
      await load()
      onChanged()
    } catch (err) {
      setError(errorMessage(err))
    }
  }

  async function handleDelete() {
    try {
      await api.deletePreorder(preorderId)
      onDeleted()
    } catch (err) {
      setError(errorMessage(err))
    }
  }

  if (!preorder) {
    return <section>{error ? <p role="alert">{error}</p> : <p>Loading...</p>}</section>
  }

  return (
    <section>
      <h2>{preorder.itemName}</h2>
      <p>
        Store: {preorder.storeName} | Total: {formatMoney(preorder.totalPrice)} | Paid:{' '}
        {formatMoney(preorder.amountPaid)} | <strong>Due: {formatMoney(preorder.amountDue)}</strong> |
        Expected: {preorder.expectedArrival ?? 'TBA'}
      </p>

      <label>
        Status{' '}
        <select value={preorder.status} onChange={(e) => handleStatusChange(e.target.value as PreorderStatus)}>
          {STATUSES.map((s) => (
            <option key={s} value={s}>
              {s}
            </option>
          ))}
        </select>
      </label>

      <h3>Payments</h3>
      {payments.length === 0 ? (
        <p>No payments yet.</p>
      ) : (
        <ul>
          {payments.map((pay) => (
            <li key={pay.id}>
              {pay.paidOn}: {formatMoney(pay.amount)}
            </li>
          ))}
        </ul>
      )}

      <form onSubmit={handleAddPayment}>
        <label>
          Amount{' '}
          <input
            type="number"
            step="0.01"
            min="0.01"
            value={amount}
            onChange={(e) => setAmount(e.target.value)}
            required
          />
        </label>{' '}
        <label>
          Paid on <input type="date" value={paidOn} onChange={(e) => setPaidOn(e.target.value)} required />
        </label>{' '}
        <button type="submit">Add payment</button>
      </form>

      {error && <p role="alert">{error}</p>}

      <p>
        {confirmingDelete ? (
          <>
            Delete this preorder and all its payments?{' '}
            <button type="button" onClick={handleDelete}>Yes, delete</button>{' '}
            <button type="button" onClick={() => setConfirmingDelete(false)}>Cancel</button>
          </>
        ) : (
          <button type="button" onClick={() => setConfirmingDelete(true)}>Delete preorder</button>
        )}
      </p>
    </section>
  )
}
