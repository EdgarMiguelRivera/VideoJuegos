public class Main {
    public static void main(String[] args) {
        Juegos GTA = new Juegos();
        GTA.setTitulo("GTA XI");
        GTA.setGenero("Acción / Mundo");
        GTA.setClasificacion("M (Mature +17)");
        GTA.setAno("2026");
        
        System.out.println(GTA.getTitulo());
        System.out.println(GTA.getGenero());
        System.out.println(GTA.getClasificacion());
        System.out.println(GTA.getAno());
        
        Juegos Zelda = new Juegos();
        Zelda.setTitulo("Zelda");
        Zelda.setGenero("Acción / Aventura");
        Zelda.setClasificacion("E10+ (Everyone 10+)");
        Zelda.setAno("2023");

        System.out.println(Zelda.getTitulo());
        System.out.println(Zelda.getGenero());
        System.out.println(Zelda.getClasificacion());
        System.out.println(Zelda.getAno());


        Juegos Elden = new Juegos();
        Elden.setTitulo("Elden Ring");
        Elden.setGenero("Acción RPG / Soulslike");
        Elden.setClasificacion("M (Mature +17)");
        Elden.setAno("2022");

        System.out.println(Elden.getTitulo());
        System.out.println(Elden.getGenero());
        System.out.println(Elden.getClasificacion());
        System.out.println(Elden.getAno());

        Juegos Minecraft = new Juegos();
        Minecraft.setTitulo("Minecraft");
        Minecraft.setGenero("Sandbox / Supervivencia");
        Minecraft.setClasificacion("E10+ (Everyone 10+)");
        Minecraft.setAno("2011");

        System.out.println(Minecraft.getTitulo());
        System.out.println(Minecraft.getGenero());
        System.out.println(Minecraft.getClasificacion());
        System.out.println(Minecraft.getAno());

        Juegos Resident = new Juegos();
        Resident.setTitulo("Resident Evil");
        Resident.setGenero("Survival Horror");
        Resident.setClasificacion("M (Mature +17)");
        Resident.setAno("2026");

        System.out.println(Resident.getTitulo());
        System.out.println(Resident.getGenero());
        System.out.println(Resident.getClasificacion());
        System.out.println(Resident.getAno());
    }
}