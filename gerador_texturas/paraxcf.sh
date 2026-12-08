#!/usr/bin/env bash
# Converte todos os PNG de uma pasta em XCF do GIMP (para retocar à mão).
# Uso:  ./paraxcf.sh ~/Downloads/texturas_novas
# Obs.: o GIMP do snap só enxerga pastas da sua home que não sejam ocultas (nada de /tmp).
set -euo pipefail
PASTA="$(realpath "${1:?informe a pasta com os PNG}")"
gimp -i -n --batch-interpreter=python-fu-eval -b "
import glob, os
import gi
gi.require_version('Gimp', '3.0')
from gi.repository import Gimp, Gio
for png in sorted(glob.glob('$PASTA/*.png')):
    img = Gimp.file_load(Gimp.RunMode.NONINTERACTIVE, Gio.File.new_for_path(png))
    xcf = os.path.splitext(png)[0] + '.xcf'
    Gimp.file_save(Gimp.RunMode.NONINTERACTIVE, img, Gio.File.new_for_path(xcf), None)
    img.delete()
    print('xcf:', xcf)
" --quit
