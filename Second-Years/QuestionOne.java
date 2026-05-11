package secondYears;

public class QuestionOne {

    public static class Entity implements Runnable {

    private Object leftUtility;
    private Object rightUtility;


    public Entity(Object leftUtility, Object rightUtility) {
        this.leftUtility = leftUtility;
        this.rightUtility = rightUtility;
    }

    @Override
    public void run() {
        try {
            while (true) {
                
                doAction(System.nanoTime() + ": Thinking");
                synchronized (leftUtility) {
                    doAction(
                      System.nanoTime() 
                        + ": Picked up left utility");
                    synchronized (rightUtility) {
                        // eating
                        doAction(
                          System.nanoTime() 
                            + ": Picked up right utility - eating"); 
                        
                        doAction(
                          System.nanoTime() 
                            + ": Put down right utility");
                    }
                    
                    doAction(
                      System.nanoTime() 
                        + ": Put down left utility. Back to thinking");
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
    }

    private void doAction(String action) throws InterruptedException {
    System.out.println(Thread.currentThread().getName() + " " + action);
    Thread.sleep(((int) (Math.random() * 100)));

    }
}

    public static void main(String[] args) throws Exception {

        final Entity[] entities = new Entity[5];
        Object[] utilities = new Object[entities.length];

        for (int i = 0; i < utilities.length; i++) {
            utilities[i] = new Object();
        }

        for (int i = 0; i < entities.length; i++) {
            Object leftUtility = utilities[i];
            Object rightUtility = utilities[(i + 1) % utilities.length];

            if (i == entities.length - 1) {
                
                entities[i] = new Entity(rightUtility, leftUtility); 
            } else {
                entities[i] = new Entity(leftUtility, rightUtility);
            }
            
            Thread t = new Thread(entities[i], "Entity " + (i + 1));
            t.start();
        }
    }
}
