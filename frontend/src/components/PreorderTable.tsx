import type { Preorder } from '../types.ts'
import { formatMoney } from '../format.ts'

interface Props {
  preorders: Preorder[]
  selectedId: number | null
  onSelect: (id: number) => void
}

export default function PreorderTable({ preorders, selectedId, onSelect }: Props) {
  if (preorders.length === 0) {
    return <p>No preorders yet.</p>
  }

  return (
    <table border={1} cellPadding={4}>
      <thead>
        <tr>
          <th>Item</th>
          <th>Store</th>
          <th>Total</th>
          <th>Paid</th>
          <th>Due</th>
          <th>Expected</th>
          <th>Status</th>
          <th></th>
        </tr>
      </thead>
      <tbody>
        {preorders.map((p) => (
          <tr key={p.id}>
            <td>{p.itemName}</td>
            <td>{p.storeName}</td>
            <td>{formatMoney(p.totalPrice)}</td>
            <td>{formatMoney(p.amountPaid)}</td>
            <td>{formatMoney(p.amountDue)}</td>
            <td>{p.expectedArrival ?? 'TBA'}</td>
            <td>{p.status}</td>
            <td>
              <button type="button" onClick={() => onSelect(p.id)} disabled={p.id === selectedId}>
                {p.id === selectedId ? 'Selected' : 'Details'}
              </button>
            </td>
          </tr>
        ))}
      </tbody>
    </table>
  )
}
