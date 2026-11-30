import { useState, type FormEvent } from 'react'
import { api, errorMessage } from '../api.ts'
import type { Store } from '../types.ts'

interface Props {
  stores: Store[]
  onChanged: () => void
}

export default function StoreSection({ stores, onChanged }: Props) {
  const [name, setName] = useState('')
  const [website, setWebsite] = useState('')
  const [error, setError] = useState<string | null>(null)

  async function handleSubmit(event: FormEvent) {
    event.preventDefault() // stop the browser's full-page form submit
    try {
      await api.createStore({ name, website })
      setName('')
      setWebsite('')
      setError(null)
      onChanged()
    } catch (err) {
      setError(errorMessage(err))
    }
  }

  return (
    <section>
      <h2>Stores</h2>
      <form onSubmit={handleSubmit}>
        <label>
          Name <input value={name} onChange={(e) => setName(e.target.value)} required />
        </label>{' '}
        <label>
          Website <input type="url" value={website} onChange={(e) => setWebsite(e.target.value)} />
        </label>{' '}
        <button type="submit">Add store</button>
      </form>
      {error && <p role="alert">{error}</p>}

      {stores.length === 0 ? (
        <p>No stores yet.</p>
      ) : (
        <ul>
          {stores.map((store) => (
            <li key={store.id}>
              {store.name}
              {store.website && (
                <>
                  {' '}
                  (<a href={store.website} target="_blank" rel="noreferrer">{store.website}</a>)
                </>
              )}
            </li>
          ))}
        </ul>
      )}
    </section>
  )
}
