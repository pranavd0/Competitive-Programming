/*
 * Platform: GeeksforGeeks
 * Problem: Delete Middle of Linked List
 * URL: https://www.geeksforgeeks.org/problems/delete-middle-of-linked-list/1
 * Language: C++
 * Difficulty: Easy
 * Topics: Flipkart, Amazon, Microsoft, Linked List, two-pointer-algorithm
 * Runtime: 0.24 s
 * Memory: N/A
 * Synced: 2026-12-19T18:10:45.867Z
 */

/* Node Structure
struct Node {
    int data;
    struct Node* next;
    Node(int x) {
        data = x;
        next = nullptr;
    }
}; */

class Solution {
  public:
    Node* deleteMid(Node* head) {
        // code here
        if(head==NULL || head->next == NULL)
        {
            return NULL;
        }
        
        struct Node *fast=head->next->next;
        struct Node *slow=head;
        
        while(fast!=NULL && fast->next!=NULL)
        {
            fast=fast->next->next;
            slow=slow->next;
        }
        
        struct Node *toDel = slow->next;
        slow->next=slow->next->next;
        delete toDel;
        
        return head;
    }
};
