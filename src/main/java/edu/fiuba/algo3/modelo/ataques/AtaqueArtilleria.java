    package edu.fiuba.algo3.modelo.ataques;

    import edu.fiuba.algo3.modelo.Casilla;
    import edu.fiuba.algo3.modelo.Trayectoria;
    import edu.fiuba.algo3.modelo.empujes.EmpujeAdyacente;

    public class AtaqueArtilleria extends Ataque {
        public AtaqueArtilleria() {
            super(1, new EmpujeAdyacente());
        }

        @Override
        public boolean puedeAtacar(Trayectoria trayectoria) {
            return true;
        }

        @Override
        public void recorrer(Trayectoria trayectoria) {
        // Deberia recorrer todas las casillas hasta que una NO este libre, De ahi hit!. 
            Casilla destino = trayectoria.getDestino();
            destino.recibirAtaque(this);

        }
    }
