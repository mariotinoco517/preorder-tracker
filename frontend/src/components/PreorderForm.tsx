import { useState, type FormEvent } from 'react'
import { api, errorMessage } from '../api.ts'
import type { Store } from '../types.ts'

interface Props {
  stores: Store[]
  onCreated: () => void
}

export default function PreorderForm({ stores, onCreated }: Props) {
  const [itemName, setItemName] = useState('')
  const [totalPrice, setTotalPrice] = useState('')
  const [expectedArrival, setExpectedArrival] = useState('')
  const [storeId, setStoreId] = useState('')
  const [error, setError] = useState<string | null>(null)

  async function handleSubmit(event: FormEvent) {
    event.preventDefault()
    try {
      await api.createPreorder({
        itemName,
        totalPrice,
        expectedArrival: expectedArrival || null,
        storeId: Number(storeId),
      })
      setItemName('')
      setTotalPrice('')
      setExpectedArrival('')
      setError(null)
      onCreated()
    } catch (err) {
      setError(errorMessage(err))
    }
  }

  if (stores.length === 0) {
    return <p>Add a store first, then you can log preorders.</p>
  }

  return (
    <form onSubmit={handleSubmit}>
      <fieldset>
        <legend>New preorder</legend>
        <label>
          Item <input value={itemName} onChange={(e) => setItemName(e.target.value)} required />
        </label>{' '}
        <label>
          Total price{' '}
          <input
            type="number"
            step="0.01"
            min="0.01"
            value={totalPrice}
            onChange={(e) => setTotalPrice(e.target.value)}
            required
          />
        </label>{' '}
        <label>
          Expected arrival{' '}
          <input type="date" value={expectedArrival} onChange={(e) => setExpectedArrival(e.target.value)} />
        </label>{' '}
        <label>
          Store{' '}
          <select value={storeId} onChange={(e) => setStoreId(e.target.value)} required>
            <option value="">Choose...</option>
            {stores.map((store) => (
              <option key={store.id} value={store.id}>
                {store.name}
              </option>
            ))}
          </select>
        </label>{' '}
        <button type="submit">Add preorder</button>
      </fieldset>
      {error && <p role="alert">{error}</p>}
    </form>
  )
}
