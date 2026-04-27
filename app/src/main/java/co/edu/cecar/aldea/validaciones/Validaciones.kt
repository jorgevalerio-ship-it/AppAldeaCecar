package co.edu.cecar.aldea.validaciones

fun validarCambioPassword(
    contrasenaActualState: String,
    contrasenaNuevaState: String,
    confirmarContrasenaState: String,
): String {

    if (contrasenaActualState.isBlank() || contrasenaNuevaState.isBlank() || confirmarContrasenaState.isBlank()) {
        return "Todos los campos son obligatorios"
    }

    if (contrasenaNuevaState != confirmarContrasenaState) {
        return "Las contraseñas nuevas no coinciden"
    }

    if (contrasenaNuevaState.length < 6) {
        return "La nueva contraseña debe tener al menos 6 caracteres"
    }

    return ""
}
fun validarusuario(usuarioState: String): Boolean{
    return usuarioState.endsWith("@cecar.edu.co")

}
