/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.util.UUID;

/**
 *
 * @author YEHIA
 */
public final class IdGenerator {

        private IdGenerator() {
            // Utility class: create IDs without creating an IdGenerator object.
        }

        public static String generateId(String prefix) {
            String uniquePart = UUID.randomUUID()
                    .toString()
                    .substring(0, 8)
                    .toUpperCase();

            return prefix + "-" + uniquePart;
        }

    }
