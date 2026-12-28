import java.util.*;
public class Main
{
	static int currentThread = 1;
	static int currentValue = 1;
	static final int LIMIT = 15;
	static final Object myLock = new Object();

	public static void main(String[] args) {
		System.out.println("Hello World");

		Thread one = new Thread(() -> {
			while(true) {
				synchronized(myLock) {
					if(currentValue==LIMIT+1) break;
					if(currentThread%3 == 1) {
						System.out.println("current Thread 1 " + currentValue++);
						currentThread++;
						myLock.notifyAll();
					} else {
						try {
							myLock.wait();
						} catch (InterruptedException e) {}
					}
				}
			}
		});

		Thread two = new Thread(() -> {
			while(true) {
				synchronized(myLock) {
					if(currentValue==LIMIT+1) break;
					if(currentThread%3 == 2) {
						System.out.println("current Thread 2 " + currentValue++);
						currentThread++;
						myLock.notifyAll();
					} else {
						try {
							myLock.wait();
						} catch (InterruptedException e) {}
					}
				}
			}
		});

		Thread three = new Thread(() -> {
			while(true) {
				synchronized(myLock) {
					if(currentValue==LIMIT+1) break;
					if(currentThread%3 == 0) {
						System.out.println("current Thread 3 " + currentValue++);
						currentThread++;
						myLock.notifyAll();
					} else {
						try {
							myLock.wait();
						} catch (InterruptedException e) {}
					}
				}
			}
		});

		one.start();
		two.start();
		three.start();
	}
}


// V2
import java.util.*;

public class Main {

    static int currentThread = 1;
    static int currentValue = 1;
    static final int LIMIT = 15;
    static final Object myLock = new Object();

    public static void main(String[] args) {

        Thread one = new Thread(() -> {
            while (true) {
                synchronized (myLock) {

                    while (currentValue <= LIMIT && currentThread % 3 != 1) {
                        try {
                            myLock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }

                    if (currentValue > LIMIT) break;

                    System.out.println("current Thread 1 " + currentValue++);
                    currentThread++;
                    myLock.notifyAll();
                }
            }
        });

        Thread two = new Thread(() -> {
            while (true) {
                synchronized (myLock) {

                    while (currentValue <= LIMIT && currentThread % 3 != 2) {
                        try {
                            myLock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }

                    if (currentValue > LIMIT) break;

                    System.out.println("current Thread 2 " + currentValue++);
                    currentThread++;
                    myLock.notifyAll();
                }
            }
        });

        Thread three = new Thread(() -> {
            while (true) {
                synchronized (myLock) {

                    while (currentValue <= LIMIT && currentThread % 3 != 0) {
                        try {
                            myLock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }

                    if (currentValue > LIMIT) break;

                    System.out.println("current Thread 3 " + currentValue++);
                    currentThread++;
                    myLock.notifyAll();
                }
            }
        });

        one.start();
        two.start();
        three.start();
    }
}
