import { useCallback, useEffect, useState } from 'react'
import { api, errorMessage } from './api.ts'
import type { Preorder, Store } from './types.ts'
import StoreSection from './components/StoreSection.tsx'
import PreorderForm from './components/PreorderForm.tsx'
import PreorderTable from './components/PreorderTable.tsx'
import PreorderDetail from './components/PreorderDetail.tsx'

export default function App() {
  const [stores, setStores] = useState<Store[]>([])
  const [preorders, setPreorders] = useState<Preorder[]>([])
  const [selectedId, setSelectedId] = useState<number | null>(null)
  const [error, setError] = useState<string | null>(null)

  // One function that re-fetches everything. Called on mount and after any change.
  // Simple and always correct; fine at this app's size.
  const refresh = useCallback(async () => {
    try {
      const [storeList, preorderList] = await Promise.all([api.listStores(), api.listPreorders()])
      setStores(storeList)
      setPreorders(preorderList)
      setError(null)
    } catch (err) {
      setError(errorMessage(err))
    }
  }, [])

  useEffect(() => {
    void refresh()
  }, [refresh])

  return (
    <main>
      <h1>Preorder Tracker</h1>
      {error && <p role="alert">Error: {error}</p>}

      <StoreSection stores={stores} onChanged={refresh} />

      <section>
        <h2>Preorders</h2>
        <PreorderForm stores={stores} onCreated={refresh} />
        <PreorderTable preorders={preorders} selectedId={selectedId} onSelect={setSelectedId} />
      </section>

      {selectedId !== null && (
        <PreorderDetail
          // key resets the detail component's internal state when a different preorder is selected
          key={selectedId}
          preorderId={selectedId}
          onChanged={refresh}
          onDeleted={() => {
            setSelectedId(null)
            void refresh()
          }}
        />
      )}
    </main>
  )
}
