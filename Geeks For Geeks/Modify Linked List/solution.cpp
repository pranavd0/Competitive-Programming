/*
 * Platform: GeeksforGeeks
 * Problem: Modify Linked List
 * URL: https://www.geeksforgeeks.org/problems/modify-linked-list-1-0546/1
 * Language: C++
 * Difficulty: Medium
 * Topics: Amazon, Linked List
 * Runtime: 0.21 s
 * Memory: N/A
 * Synced: 2026-12-24T04:04:35.273Z
 */

/* Node Structure
class Node {
  public:
    int data;
    Node* next;

    Node(int x) {
        data = x;
        next = nullptr;
    }
};
*/

class Solution {
  public:
    Node* modifyTheList(Node* head) {
        // code here
        if(head==NULL || head->next == NULL)
        {
            return head;
        }
        
        Node *fast=head->next;
        Node *slow=head;
        
        while(fast!=NULL && fast->next!=NULL)
        {
            fast=fast->next->next;
            slow=slow->next;
        }
        
        Node* revH = reverse(slow->next);
        
        Node* temp = revH;
        
        fast = head; 
        
        while(temp!=NULL)
        {
            int Values=temp->data-fast->data;
            
            temp->data=fast->data;
            
            fast->data=Values;
            
            temp=temp->next;
            fast=fast->next;
        }
        
        reverse(revH);
        
        return head;
        
    }
    
    Node* reverse(Node* head)
    {
        Node *curr = head;
        Node *prev = NULL;
        Node *Next = head;
        
        while(curr!=NULL)
        {
            Next = curr->next;
            curr->next = prev;
            prev = curr;
            curr = Next;
        }
        
        return prev;
    }
};
