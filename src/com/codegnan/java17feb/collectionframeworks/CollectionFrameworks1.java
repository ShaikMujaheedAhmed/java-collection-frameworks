package com.codegnan.java17feb.collectionframeworks;

import java.util.ArrayList;

public class CollectionFrameworks1 {

	public static void main(String[] args) {
		
		/*Integer data1 = 10;
		Double data2 = 2.52;
		Short data3 = (short)100;
		Character data4 = 'e';
		Byte data5 = (byte)10;
		Boolean data6 = true;
		Long data7 = 100000L;
		Float data8 = 1.2f;*/
		
		
		/*Integer data1 = new Integer(10);
		Double data2 = new Double("2.52");
		Short data3 = new Short((short)100);
		Character data4 = new Character('e');
		Byte data5 = new Byte((byte)10);
		Boolean data6 = new Boolean(true);
		Long data7 = new Long(100000);
		Float data8 = new Float(1.2);*/
		
		ArrayList list = new ArrayList();
		list.add(10);
		list.add(2.5);
		list.add(10000L);
		list.add((byte)10);
		list.add((short)20);
		list.add(true);
		list.add(1.2f);
		list.add('e');
		
		System.out.println(list);

	}

}
