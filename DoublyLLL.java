class node
{
    public int data;
    public node next;
    public node prev;
}

class DoublyLinearLL
{
    private node first;
    private int iCount;

    public DoublyLinearLL()
    {
        first = null;
        iCount = 0;
    }

    public void Display()
    {
        node temp = null;

        temp = first;

        System.out.print("null <- ");

        while(temp != null)
        {
            System.out.print("| "+temp.data+" | ->");
            temp = temp.next;
        }

        System.out.println(" null");
    }

    public int Count()
    {
        return iCount;
    }

    public void InsertFirst(int no)
    {
        node newn = null;

        newn = new node();

        newn.data = no;
        newn.next = null;
        newn.prev = null;

        if(first == null)
        {
            first = newn;
        }
        else
        {
            newn.next = first;
            first.prev = newn;
            first = newn;
        }

        iCount++;
    }

    public void InsertLast(int no)
    {
        node newn = null;
        node temp= null;

        newn = new node();

        newn.data = no;
        newn.next = null;
        newn.prev = null;

        if(first == null)
        {
            first = newn;
        }
        else
        {
            temp = first;

            while(temp.next != null)
            {
                temp = temp.next;
            }

            newn.prev = temp;
            temp.next = newn;
        }

        iCount++;
    }
    
    public void InsertAtPosition(int no, int pos)
    {
        node newn = null;
        node temp = null;

        int iCnt = 0;

        if(pos < 1 || pos > iCount+1)
        {
            System.out.println("Invalid position");
            return;
        }

        if(pos == 1)
        {
            InsertFirst(no);
        }
        else if(pos == iCount+1)
        {
            InsertLast(no);
        }
        else
        {
            newn = new node();

            newn.data = no;
            newn.next = null;
            newn.prev = null;

            temp = first;

            for(iCnt = 1; iCnt < pos-1; iCnt++)
            {
                temp = temp.next;
            }

            newn.next = temp.next;
            newn.next.prev = newn;
            temp.next = newn;
            newn.prev = temp;

            iCount++;
        }
    }

    public void DeleteFirst()
    {
        if(first == null)
        {
            return;
        }
        else if(first.next == null)
        {
            first = null;
        }
        else
        {
            first = first.next;
            first.prev = null;
        }

        iCount--;
    }

    public void DeleteLast()
    {
        node temp = null;

        if(first == null)
        {
            return;
        }
        else if(first.next == null)
        {
            first = null;
        }
        else
        {
            temp = first;

            while(temp.next.next != null)
            {
                temp = temp.next;
            }

            temp.next = null;
        }

        iCount--;
    }

    public void DeleteAtPosition(int pos)
    {
        node target = null;
        node temp = null;

        int iCnt = 0;

        if(pos < 1 || pos > iCount+1)
        {
            System.out.println("Invalid position");
            return;
        }

        if(pos == 1)
        {
            DeleteFirst();
        }
        else if(pos == iCount+1)
        {
            DeleteLast();
        }
        else
        {
            temp = first;

            for(iCnt = 1; iCnt < pos-1; iCnt++)
            {
                temp = temp.next;
            }

            target = temp.next;

            temp.next = target.next;
            target.next.prev = temp;

            iCount--;
        }
    }
}

class DoublyLLL
{
    public static void main(String A[])
    {
        DoublyLinearLL dobj = new DoublyLinearLL();

        int iRet = 0;

        dobj.InsertFirst(51);
        dobj.InsertFirst(21);
        dobj.InsertFirst(11);
        dobj.InsertFirst(5);

        dobj.Display();

        iRet = dobj.Count();
        System.out.println("The number of elements in the LinkedList are : "+iRet);

        dobj.InsertLast(101);
        dobj.InsertLast(111);
        dobj.InsertLast(121);
        dobj.InsertLast(151);

        dobj.Display();

        iRet = dobj.Count();
        System.out.println("The number of elements in the LinkedList are : "+iRet);

        dobj.DeleteFirst();

        dobj.Display();

        iRet = dobj.Count();
        System.out.println("The number of elements in the LinkedList are : "+iRet);

        dobj.DeleteLast();

        dobj.Display();

        iRet = dobj.Count();
        System.out.println("The number of elements in the LinkedList are : "+iRet);

        dobj.InsertAtPosition(105,5);

        dobj.Display();

        iRet = dobj.Count();
        System.out.println("The number of elements in the LinkedList are : "+iRet);

        dobj.DeleteAtPosition(5);

        dobj.Display();

        iRet = dobj.Count();
        System.out.println("The number of elements in the LinkedList are : "+iRet);
    }
}