/**
 * Definition for singly-linked list.
 * class Node {
 * public:
 *     int data;
 *     Node *next;
 *     Node() : data(0), next(nullptr) {}
 *     Node(int x) : data(x), next(nullptr) {}
 *     Node(int x, Node *next) : data(x), next(next) {}
 * };
 */


Node* kReverse(Node* head, int k) {
    if (head == NULL || k <= 1)
        return head;

    Node* curr = head;
    Node* prevGroup = NULL;

    while (curr != NULL) {

        // Check whether k nodes are available
        Node* temp = curr;
        int count = 0;

        while (temp != NULL && count < k) {
            temp = temp->next;
            count++;
        }

        // If fewer than k nodes remain, leave them unchanged
        if (count < k)
            break;

        Node* groupHead = curr;
        Node* prev = NULL;
        Node* next = NULL;

        // Reverse k nodes
        count = 0;

        while (curr != NULL && count < k) {
            next = curr->next;
            curr->next = prev;
            prev = curr;
            curr = next;
            count++;
        }

        // Connect the previous group
        if (prevGroup == NULL) {
            head = prev;
        } else {
            prevGroup->next = prev;
        }

        // Connect the reversed group to the next group
        groupHead->next = curr;

        // Update previous group tail
        prevGroup = groupHead;
    }

    return head;
}