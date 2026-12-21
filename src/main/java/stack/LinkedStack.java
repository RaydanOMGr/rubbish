package stack;

public class LinkedStack<ContentType> implements Stack<ContentType>
{

    /* --------- Anfang der privaten inneren Klasse -------------- */

    private class StackNode
    {

        private ContentType content;
        private StackNode nextNode;

        /**
         * Ein neues Objekt vom Typ StackNode<ContentType> wird erschaffen. <br />
         * Der Inhalt wird per Parameter gesetzt. Der Verweis ist leer.
         *
         * @param pContent der Inhalt des Knotens
         */

        public StackNode(ContentType pContent)
        {
            this.content = pContent;
            this.nextNode = null;
        }

        /**
         * Der Verweis wird auf das Objekt, das als Parameter uebergeben wird,
         * gesetzt.
         *
         * @param pNext der Nachfolger des Knotens
         */

        public void setNext(StackNode pNext)
        {
            this.nextNode = pNext;
        }

        /**
         *
         * @return das Objekt, auf das der aktuelle Verweis zeigt
         */

        public StackNode getNext()
        {
            return this.nextNode;
        }

        /**
         * @return das Inhaltsobjekt vom Typ ContentType
         */

        public ContentType getContent()
        {
            return this.content;
        }
    }

    /* ----------- Ende der privaten inneren Klasse -------------- */

    private StackNode head;

    public LinkedStack()
    {
        this.head = null;
    }

    @Override
    public boolean isEmpty()
    {
        return this.head == null;
    }

    @Override
    public void push(ContentType pContent)
    {
        if(pContent == null) return;
        StackNode node = new StackNode(pContent);
        node.setNext(this.head);
        this.head = node;
    }

    @Override
    public void pop()
    {
        if(this.head == null) return;
        this.head = this.head.getNext();
    }

    @Override
    public ContentType top()
    {
        return isEmpty() ? null : this.head.getContent();
    }
}
