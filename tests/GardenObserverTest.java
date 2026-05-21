

// import java.util.ArrayList;
// import java.util.List;

// import static org.junit.Assert.assertEquals;
// import static org.junit.Assert.assertTrue;
// import org.junit.Test;

// public class GardenObserverTest {

//     @Test
//     public void testNotifyPlantInGarden() {
//         Garden garden = new Garden();
//         List <Boolean> notified = new ArrayList<>();
//         garden.addObservers((plants -> notified.add(true)));
//         garden.plantPlant("Daisy");
//         assertTrue("Observer should be notified", !notified.isEmpty());
        
//     }

//     @Test
//     public void testObserverUpdatedGarden() {
//         Garden garden = new Garden();
//         List <Integer> sizes = new ArrayList<>();
//         garden.addObservers(plants -> sizes.add(plants.size()));
//         garden.plantPlant("Daisy");
//         garden.plantPlant("Sunflower");
//         garden.plantPlant("Tulip");
//         assertEquals(2, (int) sizes.get(1));
        
//     }

    
// }
