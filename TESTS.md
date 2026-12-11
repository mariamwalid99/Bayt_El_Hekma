

| # | What I Tried | Expected Result | Actual Result |
|---|---|---|---|
| 1 | A student borrows an available book and returns it 2 days late. | Borrowing and returning succeed. The late fee is EGP 1.00 (2 × EGP 0.50 per day). | The borrow and return operations succeed. The late fee is calculated as EGP 1.00. |
| 2 | A member returns an item on time (0 late days). | The item becomes available, the member's borrowed count decreases, and the fee displayed is EGP 0.00. | The item is marked as available, the member's borrowed count is decreased, and EGP 0.00 is displayed. |
| 3 | A second member tries to borrow an item that is already borrowed. | The borrow is rejected. The item's borrower ID and both members' borrowed counts remain unchanged. | The second borrow is rejected. The item remains assigned to the original member, and the borrowed counts remain unchanged. |
| 4 | A member tries to return an item using the wrong member ID. | The return is rejected. The item's borrower ID and both members' borrowed counts remain unchanged. | The return is rejected because the member does not hold the item. The item and member records remain unchanged. |
| 5 | A student who already has 3 borrowed items tries to borrow a fourth item. | The borrow is rejected because the student borrowing limit is 3. No records change. | The fourth borrow is rejected because the student has reached the borrowing limit. No records are changed. |
| 6 | A teacher who already has 5 borrowed items tries to borrow a sixth item. | The borrow is rejected because the teacher borrowing limit is 5. No records change. | The sixth borrow is rejected because the teacher has reached the borrowing limit. No records are changed. |
| 7 | A member returns a magazine 4 days late. | The item is returned successfully and the late fee is EGP 1.00 (4 × EGP 0.25 per day). | The magazine is returned successfully and the calculated late fee is EGP 1.00. |
| 8 | A member returns a DVD 3 days late. | The item is returned successfully and the late fee is EGP 3.00 (3 × EGP 1.00 per day). | The DVD is returned successfully and the calculated late fee is EGP 3.00. |
| 9 | I enter letters instead of a number when the program asks for a menu choice or ID. | The program displays an error message, asks for valid input again, and continues without crashing. | The invalid input is rejected, an error message is displayed, and the program continues asking for input without crashing. |
| 10 | I try to add an item or register a member with a duplicate ID, or add a record when the relevant array is full. | The new record is rejected and is not stored. Existing records remain unchanged. | The new record is rejected. The duplicate ID is not added, and a full array does not accept an additional record. Existing records remain unchanged. |

## Test Summary

- Passed: 10
- Failed: 0
