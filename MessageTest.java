/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */

import org.junit.Test;
import static org.junit.Assert.*;

public class MessageTest {

    @Test
    public void testLongestMessage() {

        MessageManager manager = new MessageManager();

        manager.addStoredMessage(
                new Message(
                        1,
                        "+27838884567",
                        "Where are you? You are late! I have asked you to be on time."
                ));

        manager.addStoredMessage(
                new Message(
                        2,
                        "+27831984567",
                        "Ok, I am leaving without you."
                ));

        String expected =
                "Where are you? You are late! I have asked you to be on time.";

        assertEquals(
                expected,
                manager.longestStoredMessage()
        );
    }

    @Test
    public void testSearchByID() {

        MessageManager manager = new MessageManager();

        Message msg =
                new Message(
                        1,
                        "+27838884567",
                        "Test Message"
                );

        manager.addStoredMessage(msg);

        Message result =
                manager.searchByID(
                        msg.getMessageID()
                );

        assertNotNull(result);
    }

    @Test
    public void testDeleteByHash() {

        MessageManager manager = new MessageManager();

        Message msg =
                new Message(
                        1,
                        "+27838884567",
                        "Delete Me"
                );

        manager.addStoredMessage(msg);

        boolean deleted =
                manager.deleteByHash(
                        msg.getMessageHash()
                );

        assertTrue(deleted);
    }

    @Test
    public void testAddSentMessage() {

        MessageManager manager =
                new MessageManager();

        Message msg =
                new Message(
                        1,
                        "+27834557896",
                        "Did you get the cake?"
                );

        manager.addSentMessage(msg);

        assertNotNull(msg);
    }
    @Test
public void testSearchByRecipient() {

    MessageManager manager = new MessageManager();

    Message msg =
            new Message(
                    1,
                    "+27838884567",
                    "Where are you?"
            );

    manager.addStoredMessage(msg);

    assertEquals(
            "+27838884567",
            msg.getRecipient()
    );
}
}