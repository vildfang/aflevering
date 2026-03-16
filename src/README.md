

 klassne implementerer en hash-tabel med Open Addressing og Linear Probing til håndtering af kollisioner


Linear Probing Ved kollisioner søges sekventielt efter næste ledige indeks med formlen (hash + i) % capacity
Sletning  Slettede felter markeres med en deleted dette sikrer at søgestien ikke knækker så get() fortsat kan finde elementer placeret efter et slettet felt


Implementerer de fem kerne-metoder