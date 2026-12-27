/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
struct ListNode* removeNthFromEnd(struct ListNode* head, int n) {
    struct ListNode* temp=head;
    int count=1;

    if(head==NULL)return head;
    while(temp->next!=NULL)// this will count lenght temp->next will count lenght-1;
    {
        count++;
        temp=temp->next;
    }
    int target=count-n;

    if(target==0)
    {
        struct ListNode* temp=head;
        head=head->next;
        free(temp);
        return head;
    }

    temp=head;//reset temp to head;
    int count2=1;
    while(temp->next!=NULL)
    {
        if(count2==target)
        {
            struct ListNode* temp2=temp->next;
            temp->next=temp2->next;
            free(temp2);
            break;
        }
        else
        {
            temp=temp->next;
            count2++;
        }
    }
    return head;
    
}